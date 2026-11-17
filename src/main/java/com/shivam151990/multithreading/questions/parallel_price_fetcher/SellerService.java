package com.shivam151990.multithreading.questions.parallel_price_fetcher;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class SellerService {


    private Map<String, Integer> sellerPrice;

    public SellerService() {
        sellerPrice = new HashMap<>();
    }

    public Map<String, Integer> getPrices() {
        return Collections.unmodifiableMap(sellerPrice);
    }

    public void addPrice(String id, int price) {
        sellerPrice.put(id, price);
    }

    public int getPrice(String id) throws InterruptedException {
        TimeUnit.SECONDS.sleep(1);
        Integer price = sellerPrice.get(id);
        if (price == null) {
            throw new IllegalStateException("No price for " + id);
        }
        return price;
    }
}
