package com.shivam151990.multithreading.questions.heartbeat_monitor;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class HeartbeatMonitorService {

    private static final long START = System.currentTimeMillis();

    public static void main(String[] args) {
        DependencyService ds = new DependencyService();

        try (ScheduledExecutorService ses = Executors.newScheduledThreadPool(3)) {
            ScheduledFuture<?> m1 = monitor(ses, "dependencyOne", ds::dependencyOne);
            monitor(ses, "dependencyTwo", ds::dependencyTwo);
            monitor(ses, "dependencyThree", ds::dependencyThree);

            TimeUnit.SECONDS.sleep(20);
            m1.cancel(false);
            log("Stopped monitoring dependencyOne");
            TimeUnit.SECONDS.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static ScheduledFuture<?> monitor(ScheduledExecutorService ses, String name, Callable<Boolean> ping) {
        AtomicInteger failures = new AtomicInteger();
        AtomicInteger skip = new AtomicInteger();
        AtomicBoolean down = new AtomicBoolean();

        return ses.scheduleAtFixedRate(() -> {
            if (skip.get() > 0) {
                skip.decrementAndGet();
                return;
            }

            boolean ok;
            try {
                ok = ping.call();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            } catch (Exception e) {
                ok = false;
            }

            if (ok) {
                failures.set(0);
                if (down.getAndSet(false)) {
                    log(name + " RECOVERED");
                } else {
                    log(name + " ok");
                }
            } else {
                int f = failures.incrementAndGet();
                log(name + " failed (" + f + " in a row)");
                if (f == 3) {
                    down.set(true);
                    log("ALERT: " + name + " is DOWN");
                }
            }

            if (down.get()) {
                skip.set(4);
            }
        }, 0, 2, TimeUnit.SECONDS);
    }

    private static void log(String msg) {
        System.out.printf("%5.1fs  %s%n", (System.currentTimeMillis() - START) / 1000.0, msg);
    }
}