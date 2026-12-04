package com.shivam151990.multithreading.questions.heartbeat_monitor;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class DependencyService {

    private final Random random = new Random();

    public boolean dependencyOne() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(500);
        return true;
    }

    public boolean dependencyTwo() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(random.nextInt(4) == 0 ? 3000 : 500);
        return true;
    }

    public boolean dependencyThree() throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(500);
        if (random.nextBoolean()) {
            throw new IllegalStateException("connection refused");
        }
        return false;
    }
}