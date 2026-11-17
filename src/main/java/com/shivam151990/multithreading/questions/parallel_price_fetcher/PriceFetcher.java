package com.shivam151990.multithreading.questions.parallel_price_fetcher;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class PriceFetcher {

    public static void main(String[] args) throws InterruptedException {
        SellerService ss = new SellerService();
        List<String> sellers = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            String p = "Seller-" + i;
            sellers.add(p);
            ss.addPrice(p, i);
        }

        long start = System.currentTimeMillis();
        ExecutorService es = Executors.newFixedThreadPool(4);
        List<Future<Integer>> ans = new ArrayList<>();
        for (String s : sellers) {
            Callable<Integer> c = () -> ss.getPrice(s);
            ans.add(es.submit(c));
        }
        for (int i = 0; i < ans.size(); i++) {
            try {
                System.out.println(sellers.get(i) + ": " + ans.get(i).get());
            } catch (ExecutionException e) {
                System.out.println(sellers.get(i) + ": unavailable");
            }
        }
        long end = System.currentTimeMillis();
        System.out.println("Time taken: " + (end - start) / 1000.0 + " s");
        es.shutdown();
    }
}
