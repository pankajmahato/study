package com.shivam151990.pair_programming.sales_report;

import lombok.EqualsAndHashCode;

/**
 * Composite key used to group revenue by store and category.
 */
@EqualsAndHashCode
public class StoreCategoryKey {

    private final String storeId;
    private final String category;

    public StoreCategoryKey(String storeId, String category) {
        this.storeId = storeId;
        this.category = category;
    }

    public String getStoreId() { return storeId; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return storeId + "/" + category;
    }
}
