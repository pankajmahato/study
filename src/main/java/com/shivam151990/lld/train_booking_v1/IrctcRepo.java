package com.shivam151990.lld.train_booking_v1;

import java.util.List;

public interface IrctcRepo {

    void createSeats(Train t, int count);

    void save(TrainSchedule sc);

    List<TrainSchedule> getSchedules();

    List<Seat> getAllSeats(Train t);

    // CHANGED: takes TrainSchedule instead of Train - a seat is booked for a specific run (train + date),
    // not forever, so availability must be looked up per schedule.
    List<Seat> getAllUnbookedSeats(TrainSchedule sc);

    // ADDED (Req 5): atomically reserve ALL given seats for a booking, or none. Returns false if any is taken.
    boolean reserveSeats(TrainSchedule sc, List<Integer> seatIds, String bookingId);

    // ADDED (Req 6): free the seats held by this booking
    void releaseSeats(TrainSchedule sc, List<Integer> seatIds, String bookingId);

    // ADDED: booking storage
    void saveBooking(Booking booking);

    Booking getBooking(String bookingId);
}
