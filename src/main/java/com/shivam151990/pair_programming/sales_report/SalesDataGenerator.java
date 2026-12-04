package com.shivam151990.pair_programming.sales_report;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Random;

/**
 * Generates a large sales CSV for the performance tasks. Not part of the exercise - no bugs planted here.
 *
 * Usage: SalesDataGenerator [rows] [outputPath]
 * Default: 2,000,000 rows to target/sales_large.csv (~150 MB). The output is the same every run (fixed seed).
 *
 * The file contains the same edge cases as the sample: quoted names with commas, escaped quotes,
 * cancelled orders (~3%), exact duplicate lines (~1%) and malformed rows (~0.2%).
 */
public class SalesDataGenerator {

    private static final String[] CATEGORIES = {"GROCERY", "ELECTRONICS", "APPAREL", "STATIONERY", "HOME", "TOYS"};
    private static final String[] NAMES = {
            "Amul Milk 1L", "\"Bread, Whole Wheat\"", "USB-C Cable", "\"Running Shoes, Men\"", "T-Shirt",
            "Notebook", "\"Monitor 24\"\" FHD\"", "Coffee Mug", "\"Lego Set, 500 pcs\"", "Desk Lamp"};
    private static final String[] PRICES = {"19.99", "4.35", "349.99", "1099.99", "8.20", "2.30", "99.95", "1.15", "249.00", "59.49"};

    public static void main(String[] args) throws IOException {
        int rows = args.length > 0 ? Integer.parseInt(args[0]) : 2_000_000;
        Path out = Path.of(args.length > 1 ? args[1] : "target/sales_large.csv");
        if (out.getParent() != null) {
            Files.createDirectories(out.getParent());
        }

        Random rnd = new Random(42);
        LocalDate start = LocalDate.of(2026, 11, 1);
        String previous = null;

        long t0 = System.nanoTime();
        try (BufferedWriter w = Files.newBufferedWriter(out)) {
            w.write("order_id,store_id,sku,product_name,category,quantity,unit_price,order_date,status");
            w.newLine();

            for (int i = 0; i < rows; i++) {
                int roll = rnd.nextInt(1000);
                String line;
                if (roll < 10 && previous != null) {
                    line = previous;                                            // exact duplicate (retry)
                } else if (roll < 12) {
                    line = "O" + (100000 + i) + ",S" + (1 + rnd.nextInt(50)) + ",SKU-BROKEN";   // malformed
                } else {
                    int item = rnd.nextInt(NAMES.length);
                    String orderId = "O" + (100000 + i / 3);                    // ~3 lines per order
                    String store = String.format("S%02d", 1 + rnd.nextInt(50));
                    String sku = "SKU-" + (item * 100 + rnd.nextInt(200));
                    String category = CATEGORIES[(item + sku.length()) % CATEGORIES.length];
                    int qty = 1 + rnd.nextInt(20);
                    String date = start.plusDays(rnd.nextInt(30)).toString();
                    String status = roll < 42 ? "CANCELLED" : "COMPLETED";
                    line = String.join(",", orderId, store, sku, NAMES[item], category,
                            String.valueOf(qty), PRICES[item], date, status);
                }
                w.write(line);
                w.newLine();
                previous = line;
            }
        }
        long ms = (System.nanoTime() - t0) / 1_000_000;
        System.out.printf("Wrote %,d rows to %s (%,d MB) in %d ms%n",
                rows, out.toAbsolutePath(), Files.size(out) / (1024 * 1024), ms);
    }
}
