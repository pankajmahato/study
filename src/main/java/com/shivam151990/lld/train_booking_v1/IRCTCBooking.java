package com.shivam151990.lld.train_booking_v1;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class IRCTCBooking {

    public static void main(String[] args) {
        Train t1 = new Train("id1");
        Train t2 = new Train("id2");

        Station s1 = new Station("s1", 1);
        Station s2 = new Station("s2", 2);
        Station s3 = new Station("s3", 3);
        Station s4 = new Station("s4", 4);
        Station s5 = new Station("s5", 5);

        TrainSchedule sc1 = new TrainSchedule(t1, List.of(s1, s2, s5), LocalDate.of(2026,  12, 5));
        TrainSchedule sc2 = new TrainSchedule(t2, List.of(s1, s3, s4), LocalDate.of(2026,  12, 10));

        IrctcRepo repo = new InMemIrctcRepo();
        repo.save(sc1);
        repo.save(sc2);
        // ADDED: seats were never created, so nothing could be booked
        repo.createSeats(t1, 5);
        repo.createSeats(t2, 3);

        // ADDED: runner walking through each README requirement
        BookingService service = new BookingService(repo);

        section("Req 1 & 2: search s1 -> s5 on 5 Dec");
        List<TrainSchedule> found = service.search("s1", "s5", LocalDate.of(2026, 12, 5));
        found.forEach(sc -> System.out.println("Found train " + sc.getTrain().getId() + " on " + sc.getDeparture()));
        System.out.println("Reverse s5 -> s1 (wrong direction): " + service.search("s5", "s1", LocalDate.of(2026, 12, 5)).size() + " trains");
        System.out.println("s1 -> s5 on 6 Dec (no run): " + service.search("s1", "s5", LocalDate.of(2026, 12, 6)).size() + " trains");

        TrainSchedule run = found.get(0);

        section("Req 3: available seats");
        printSeats(service, run);

        section("Req 4: book multiple seats");
        Booking b1 = service.book("alice", run, List.of(1, 2));
        System.out.println(b1);
        service.confirm(b1.getId());
        System.out.println("After payment: " + b1);
        printSeats(service, run);

        section("Req 5: same seat cannot be booked twice");
        try {
            service.book("bob", run, List.of(2, 3));
        } catch (IllegalStateException ex) {
            System.out.println("Bob rejected: " + ex.getMessage());
        }
        printSeats(service, run);   // seat 3 must still be free (all-or-nothing)

        section("Req 5: 10 users race for seat 5 at the same time");
        AtomicInteger winners = new AtomicInteger();
        ExecutorService pool = Executors.newFixedThreadPool(10);
        CountDownLatch start = new CountDownLatch(1);
        for (int i = 0; i < 10; i++) {
            String user = "user" + i;
            pool.submit(() -> {
                try {
                    start.await();
                    service.book(user, run, List.of(5));
                    winners.incrementAndGet();
                    System.out.println(user + " got seat 5");
                } catch (Exception ignored) {
                    // seat already taken by someone else
                }
            });
        }
        start.countDown();
        pool.shutdown();
        try {
            pool.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Winners: " + winners.get() + " (expected 1)");

        section("Req 6 & 7: cancellation frees the seats");
        service.cancel(b1.getId());
        System.out.println(b1);
        printSeats(service, run);
        try {
            service.confirm(b1.getId());
        } catch (IllegalStateException ex) {
            System.out.println("Confirm after cancel rejected: " + ex.getMessage());
        }
    }

    private static void section(String title) {
        System.out.println("\n--- " + title + " ---");
    }

    private static void printSeats(BookingService service, TrainSchedule sc) {
        System.out.println("Available seats: " + service.getAvailableSeats(sc).stream().map(Seat::getId).toList());
    }
}
