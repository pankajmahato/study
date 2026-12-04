package com.shivam151990.pair_programming.sales_report;

import java.util.Map;

/**
 * Result of processing a sales file. All money values are in paise (1 rupee = 100 paise).
 */
public class SalesReport {

    private final long totalRevenuePaise;
    private final Map<String, Long> revenueByStore;
    private final Map<StoreCategoryKey, Long> revenueByStoreCategory;
    private final Map<String, Long> topSkusByQuantity;   // ordered: best seller first
    private final int validRows;
    private final int cancelledRows;
    private final int duplicateRows;
    private final int invalidRows;

    public SalesReport(long totalRevenuePaise,
                       Map<String, Long> revenueByStore,
                       Map<StoreCategoryKey, Long> revenueByStoreCategory,
                       Map<String, Long> topSkusByQuantity,
                       int validRows, int cancelledRows, int duplicateRows, int invalidRows) {
        this.totalRevenuePaise = totalRevenuePaise;
        this.revenueByStore = revenueByStore;
        this.revenueByStoreCategory = revenueByStoreCategory;
        this.topSkusByQuantity = topSkusByQuantity;
        this.validRows = validRows;
        this.cancelledRows = cancelledRows;
        this.duplicateRows = duplicateRows;
        this.invalidRows = invalidRows;
    }

    public long getTotalRevenuePaise() { return totalRevenuePaise; }
    public Map<String, Long> getRevenueByStore() { return revenueByStore; }
    public Map<StoreCategoryKey, Long> getRevenueByStoreCategory() { return revenueByStoreCategory; }
    public Map<String, Long> getTopSkusByQuantity() { return topSkusByQuantity; }
    public int getValidRows() { return validRows; }
    public int getCancelledRows() { return cancelledRows; }
    public int getDuplicateRows() { return duplicateRows; }
    public int getInvalidRows() { return invalidRows; }

    /** Revenue (paise) for one store + category, or 0 if none. */
    public long revenueFor(String storeId, String category) {
        return revenueByStoreCategory.getOrDefault(new StoreCategoryKey(storeId, category), 0L);
    }
}
