package com.shivam151990.lld.train_booking_v1;

import java.util.*;

public class InMemIrctcRepo implements IrctcRepo {

    // FIX: maps/lists were never initialized -> NullPointerException on first use
    private final Map<Train, List<Seat>> trainSeats = new HashMap<>();
    private final List<TrainSchedule> schedules = new ArrayList<>();

    // ADDED: booked state per schedule (train run on a date): schedule -> (seatId -> bookingId).
    // Seat itself stays static (just an id), so the same seat can be booked on different dates.
    private final Map<TrainSchedule, Map<Integer, String>> bookedSeats = new HashMap<>();
    private final Map<String, Booking> bookings = new HashMap<>();

    // All methods are synchronized so concurrent users see a consistent state (Req 5).
    @Override
    public synchronized void createSeats(Train t, int count) {
        trainSeats.putIfAbsent(t, new ArrayList<>());
        for (int i = 1; i <= count; i++) {
            trainSeats.get(t).add(new Seat(i));
        }
    }

    @Override
    public synchronized void save(TrainSchedule sc) {
        schedules.add(sc);
    }

    @Override
    public synchronized List<TrainSchedule> getSchedules() {
        // FIX: return a copy so callers can iterate safely while other threads add schedules
        return List.copyOf(schedules);
    }

    @Override
    public synchronized List<Seat> getAllSeats(Train t) {
        return List.copyOf(trainSeats.getOrDefault(t, List.of()));
    }

    @Override
    public synchronized List<Seat> getAllUnbookedSeats(TrainSchedule sc) {
        // FIX: completed the empty filter() - keep seats not booked for this schedule
        Map<Integer, String> booked = bookedSeats.getOrDefault(sc, Map.of());
        return trainSeats.getOrDefault(sc.getTrain(), List.of()).stream()
                .filter(seat -> !booked.containsKey(seat.getId()))
                .toList();
    }

    @Override
    public synchronized boolean reserveSeats(TrainSchedule sc, List<Integer> seatIds, String bookingId) {
        Set<Integer> validIds = new HashSet<>();
        for (Seat s : trainSeats.getOrDefault(sc.getTrain(), List.of())) {
            validIds.add(s.getId());
        }
        Map<Integer, String> booked = bookedSeats.computeIfAbsent(sc, k -> new HashMap<>());

        // Check first, then book - both inside the same lock, so no two users can get the same seat
        for (Integer id : seatIds) {
            if (!validIds.contains(id) || booked.containsKey(id)) {
                return false;
            }
        }
        for (Integer id : seatIds) {
            booked.put(id, bookingId);
        }
        return true;
    }

    @Override
    public synchronized void releaseSeats(TrainSchedule sc, List<Integer> seatIds, String bookingId) {
        Map<Integer, String> booked = bookedSeats.getOrDefault(sc, new HashMap<>());
        for (Integer id : seatIds) {
            booked.remove(id, bookingId);   // only release if this booking still holds it
        }
    }

    @Override
    public synchronized void saveBooking(Booking booking) {
        bookings.put(booking.getId(), booking);
    }

    @Override
    public synchronized Booking getBooking(String bookingId) {
        return bookings.get(bookingId);
    }
}
