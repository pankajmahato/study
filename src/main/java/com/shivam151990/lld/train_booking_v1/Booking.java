package com.shivam151990.lld.train_booking_v1;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

// ADDED (Req 4, 6, 7): a booking of one or more seats on one schedule (train run on a date)
@Getter
public class Booking {
    private final String id;
    private final String userId;
    private final TrainSchedule schedule;
    private final List<Integer> seatIds;
    @Setter
    private BookingStatus status;

    public Booking(String id, String userId, TrainSchedule schedule, List<Integer> seatIds) {
        this.id = id;
        this.userId = userId;
        this.schedule = schedule;
        this.seatIds = List.copyOf(seatIds);
        this.status = BookingStatus.PENDING;
    }

    @Override
    public String toString() {
        return "Booking{" + id + ", user=" + userId + ", train=" + schedule.getTrain().getId()
                + ", date=" + schedule.getDeparture() + ", seats=" + seatIds + ", status=" + status + "}";
    }
}
