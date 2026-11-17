package com.shivam151990.multithreading.questions.first_answer_wins;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class FirstAnswerRunner {

    public static void main(String[] args) {
        TextProvider tp = new TextProvider("Hello");
        try (ExecutorService es = Executors.newFixedThreadPool(3)) {
            List<Callable<String>> res = new ArrayList<>();
            for (int i = 1; i <= 3; i++) {
                res.add(tp::getText);
            }
            String s = es.invokeAny(res, 2, TimeUnit.SECONDS);
            System.out.println(s);
        } catch (TimeoutException ex) {
            System.out.println("Timeout: no provider answered within 2 seconds");
        } catch (ExecutionException ex) {
            System.out.println("Failure: all providers failed");
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}