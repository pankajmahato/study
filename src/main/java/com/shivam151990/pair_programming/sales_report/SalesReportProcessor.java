package com.shivam151990.pair_programming.sales_report;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Reads the daily store sales export (CSV) and builds a {@link SalesReport}.
 *
 * File format (first line is a header):
 * order_id,store_id,sku,product_name,category,quantity,unit_price,order_date,status
 */
public class SalesReportProcessor {

//    private static final Map<String, Long> skuQuantity = new HashMap<>();

    public SalesReport process(String filePath, int topN) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(filePath));

        Map<String, Long> revenueByStore = new HashMap<>();
        Map<StoreCategoryKey, Long> revenueByStoreCategory = new HashMap<>();
        Set<String> seenOrders = new HashSet<>();

        long totalRevenue = 0;
        int valid = 0;
        int cancelled = 0;
        int duplicates = 0;
        int invalid = 0;
        Map<String, Long> skuQuantity = new HashMap<>();
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank()) {
                continue;
            }

            String[] p = line.split(",");

            if (p.length < 9) {
                invalid++;
                continue;
            } else if (p.length > 9) {
                List<String> tmp = new ArrayList<>();

                for (int j = 0; j < 3; j++) {
                    tmp.add(p[j]);
                }
                String productName = String.join(",", Arrays.copyOfRange(p, 3, p.length - 5));
                tmp.add(productName.replace("\"", ""));
                for (int j = p.length - 5; j < p.length; j++) {
                    tmp.add(p[j]);
                }
                p = tmp.toArray(new String[0]);
            }
            SalesRecord r = null;
            try {
                r = new SalesRecord(
                    p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(), p[4].trim(),
                    Integer.parseInt(p[5].trim()),
                    Double.parseDouble(p[6].trim()),
                    p[7].trim(), p[8].trim());

            } catch (Exception ex) {
                System.out.println("ERROR: Exception while parsing: " + ex.getMessage());
                invalid++;
                continue;
            }

            if (r.getStatus().equals("CANCELLED")) {
                cancelled++;
                continue;
            }

            if (!seenOrders.add(r.getOrderId() + "-" + r.getSku())) {
                System.out.println("DUPLICATE: " + Arrays.toString(p));
                duplicates++;
                continue;
            }

            long linePaise = Math.round(r.getUnitPrice() * 100) * r.getQuantity();

            totalRevenue += linePaise;
            revenueByStore.merge(r.getStoreId(), (long) linePaise, Long::sum);
            revenueByStoreCategory.merge(new StoreCategoryKey(r.getStoreId(), r.getCategory()), (long) linePaise, Long::sum);
            skuQuantity.merge(r.getSku(), (long) r.getQuantity(), Long::sum);
            valid++;
        }

        Map<String, Long> top = new LinkedHashMap<>();
        skuQuantity.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(topN)
                .forEach(e -> top.put(e.getKey(), e.getValue()));

        return new SalesReport(totalRevenue, revenueByStore, revenueByStoreCategory, top,
                valid, cancelled, duplicates, invalid);
    }
}
