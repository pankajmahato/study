package com.shivam151990.pair_programming.sales_report;

/**
 * One line of the store sales export.
 */
public class SalesRecord {

    private final String orderId;
    private final String storeId;
    private final String sku;
    private final String productName;
    private final String category;
    private final int quantity;
    private final double unitPrice;
    private final String orderDate;
    private final String status;

    public SalesRecord(String orderId, String storeId, String sku, String productName, String category,
                       int quantity, double unitPrice, String orderDate, String status) {
        this.orderId = orderId;
        this.storeId = storeId;
        this.sku = sku;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.orderDate = orderDate;
        this.status = status;
    }

    public String getOrderId() { return orderId; }
    public String getStoreId() { return storeId; }
    public String getSku() { return sku; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public String getOrderDate() { return orderDate; }
    public String getStatus() { return status; }
}
