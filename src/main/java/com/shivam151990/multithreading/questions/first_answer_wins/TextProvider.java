package com.shivam151990.multithreading.questions.first_answer_wins;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class TextProvider {

    private String text;
    private Random random;

    public TextProvider(String text) {
        this.text = text;
        this.random = new Random();
    }

    public String getText() throws InterruptedException {
        TimeUnit.SECONDS.sleep(random.nextInt(3) + 1);
        if (random.nextInt(3) == 0) {
            throw new IllegalStateException("Provider failed on " + Thread.currentThread().getName());
        }
        return String.format("Provided String: %s, Thread: %s", text, Thread.currentThread().getName());
    }
}
