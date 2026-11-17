package com.shivam151990.multithreading.questions.results_as_they_finish;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ResultsAsTheyFinishRunner {

    public static void main(String[] args) {
        DatabaseQueryRunner qr = new DatabaseQueryRunner();
        try(ExecutorService ex = Executors.newFixedThreadPool(3)) {
            CompletionService<String> cs = new ExecutorCompletionService<>(ex);
            List<Future<String>> futures = new ArrayList<>();
            for (int i = 10; i >= 1; i--) {
                int n = i;
                futures.add(cs.submit(() -> qr.executeQuery(n)));
            }

            for (int i = 1; i <= 5; i++) {
                Future<String> f = cs.take();
                System.out.println(i + ". " + f.get());
            }

            int cancelled = 0;
            for (Future<String> f : futures) {
                if (f.cancel(true)) {
                    cancelled++;
                }
            }
            System.out.println("Cancelled: " + cancelled);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            System.out.println("Query failed: " + e.getCause());
        }
    }
}