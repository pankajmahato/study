package com.shivam151990.pair_programming.sales_report;

import java.util.Map;

/**
 * Prints a {@link SalesReport} to the console.
 */
public class ReportPrinter {

    public void print(SalesReport report) {
        System.out.println("===== Store Sales Report =====");
        System.out.println("Valid rows     : " + report.getValidRows());
        System.out.println("Cancelled rows : " + report.getCancelledRows());
        System.out.println("Duplicate rows : " + report.getDuplicateRows());
        System.out.println("Invalid rows   : " + report.getInvalidRows());
        System.out.println("Total revenue  : " + rupees(report.getTotalRevenuePaise()));

        System.out.println("\n-- Revenue by store --");
        report.getRevenueByStore().entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println(e.getKey() + " : " + rupees(e.getValue())));

        System.out.println("\n-- Revenue by store/category --");
        report.getRevenueByStoreCategory()
                .forEach((k, v) -> System.out.println(k + " : " + rupees(v)));

        System.out.println("\n-- Top SKUs by quantity --");
        report.getTopSkusByQuantity()
                .forEach((sku, qty) -> System.out.println(sku + " : " + qty));
    }

    private String rupees(long paise) {
        return String.format("Rs %d.%02d", paise / 100, Math.abs(paise % 100));
    }
}
