package com.shivam151990.multithreading.questions.results_as_they_finish;

import java.util.concurrent.TimeUnit;

public class DatabaseQueryRunner {

    public String executeQuery(int n) throws InterruptedException {
        TimeUnit.MILLISECONDS.sleep(n * 200L);
        return String.format("Query %d executed by Thread: %s", n, Thread.currentThread().getName());
    }
}
