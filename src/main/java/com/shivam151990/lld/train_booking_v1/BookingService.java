package com.shivam151990.lld.train_booking_v1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookingService {

    private IrctcRepo repo;

    public BookingService(IrctcRepo repo) {
        this.repo = repo;
    }

    // CHANGED: public (was private) and returns TrainSchedule instead of Train,
    // because booking needs the specific run (train + date), not just the train.
    public List<TrainSchedule> search(String src, String dest, LocalDate bookDate) {
        List<TrainSchedule> schedules = repo.getSchedules();

        List<TrainSchedule> res = new ArrayList<>();
        for (TrainSchedule sc: schedules) {
            List<Station> stationSeq = sc.getStationSeq();
            // FIX (Req 1): source must come BEFORE destination in the train's station order.
            // Earlier code only checked both existed, so s5 -> s1 would wrongly match a s1 -> s5 train.
            int srcIdx = -1;
            int destIdx = -1;
            for (int i = 0; i < stationSeq.size(); i++) {
                if (stationSeq.get(i).getId().equals(src)) {
                    srcIdx = i;
                } else if (stationSeq.get(i).getId().equals(dest)) {
                    destIdx = i;
                }
            }
            if (srcIdx >= 0 && destIdx > srcIdx && sc.getDeparture().equals(bookDate)) {
                res.add(sc);
            }
        }
        return res;
    }

    // ADDED (Req 3): view available seats for a run
    public List<Seat> getAvailableSeats(TrainSchedule sc) {
        return repo.getAllUnbookedSeats(sc);
    }

    // ADDED (Req 4, 5): book one or more seats. Seats are held atomically; booking starts as PENDING.
    public Booking book(String userId, TrainSchedule sc, List<Integer> seatIds) {
        if (seatIds == null || seatIds.isEmpty()) {
            throw new IllegalArgumentException("Select at least one seat");
        }
        String bookingId = UUID.randomUUID().toString().substring(0, 8);
        if (!repo.reserveSeats(sc, seatIds, bookingId)) {
            throw new IllegalStateException("Seats " + seatIds + " not available");
        }
        Booking booking = new Booking(bookingId, userId, sc, seatIds);
        repo.saveBooking(booking);
        return booking;
    }

    // ADDED (Req 7): PENDING -> CONFIRMED (e.g. after payment succeeds)
    public synchronized Booking confirm(String bookingId) {
        Booking booking = getOrThrow(bookingId);
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new IllegalStateException("Only PENDING bookings can be confirmed, was " + booking.getStatus());
        }
        booking.setStatus(BookingStatus.CONFIRMED);
        return booking;
    }

    // ADDED (Req 6, 7): PENDING/CONFIRMED -> CANCELLED and free the seats
    public synchronized Booking cancel(String bookingId) {
        Booking booking = getOrThrow(bookingId);
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalStateException("Booking " + bookingId + " already cancelled");
        }
        repo.releaseSeats(booking.getSchedule(), booking.getSeatIds(), bookingId);
        booking.setStatus(BookingStatus.CANCELLED);
        return booking;
    }

    private Booking getOrThrow(String bookingId) {
        Booking booking = repo.getBooking(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("Booking not found: " + bookingId);
        }
        return booking;
    }
}
