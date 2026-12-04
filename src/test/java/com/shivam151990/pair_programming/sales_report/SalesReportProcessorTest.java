package com.shivam151990.pair_programming.sales_report;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Checks for the exercise. Most of these FAIL on the starting code - each one points at a bug.
 * Fix the code (not the tests) until all pass. Prices are in rupees in the CSV, paise in the report.
 */
class SalesReportProcessorTest {

    private static final String HEADER =
            "order_id,store_id,sku,product_name,category,quantity,unit_price,order_date,status";

    // ---------- helpers ----------

    private static Path csv(String... rows) throws IOException {
        Path file = Files.createTempFile("sales-", ".csv");
        file.toFile().deleteOnExit();
        Files.write(file, List.of(HEADER));
        Files.write(file, List.of(rows), java.nio.file.StandardOpenOption.APPEND);
        return file;
    }

    private static SalesReport run(Path file) throws IOException {
        return new SalesReportProcessor().process(file.toString(), 3);
    }

    // ---------- one test per expected behaviour ----------

    @Test
    void everyDataRowIsProcessed_includingTheLastOne() throws IOException {
        SalesReport r = run(csv(
                "O1,S01,SKU-1,Pen,STATIONERY,1,10.00,2026-11-01,COMPLETED",
                "O2,S01,SKU-2,Pad,STATIONERY,1,20.00,2026-11-01,COMPLETED"));

        assertEquals(2, r.getValidRows());
        assertEquals(3000, r.getTotalRevenuePaise());
    }

    @Test
    void quotedProductNameWithCommaIsParsedCorrectly() throws IOException {
        SalesReport r = run(csv(
                "O1,S01,SKU-1,\"Bread, Whole Wheat\",GROCERY,2,40.00,2026-11-01,COMPLETED",
                "O2,S01,SKU-2,\"Monitor 24\"\" FHD\",ELECTRONICS,1,100.00,2026-11-01,COMPLETED"));

        assertEquals(2, r.getValidRows());
        assertEquals(0, r.getInvalidRows());
        assertEquals(8000, r.revenueFor("S01", "GROCERY"));
        assertEquals(10000, r.revenueFor("S01", "ELECTRONICS"));
    }

    @Test
    void cancelledOrdersAreExcludedFromRevenue() throws IOException {
        SalesReport r = run(csv(
                "O1,S01,SKU-1,Shoes,APPAREL,1,1000.00,2026-11-01,CANCELLED",
                "O2,S01,SKU-2,Socks,APPAREL,1,50.00,2026-11-01,COMPLETED"));

        assertEquals(1, r.getCancelledRows());
        assertEquals(1, r.getValidRows());
        assertEquals(5000, r.getTotalRevenuePaise());
    }

    @Test
    void severalLinesOfTheSameOrderAllCount_butExactRetriesCountOnce() throws IOException {
        SalesReport r = run(csv(
                "O1,S01,SKU-1,Milk,GROCERY,1,10.00,2026-11-01,COMPLETED",
                "O1,S01,SKU-2,Eggs,GROCERY,1,20.00,2026-11-01,COMPLETED",   // same order, different item
                "O1,S01,SKU-1,Milk,GROCERY,1,10.00,2026-11-01,COMPLETED",   // retry of line 1
                "O2,S01,SKU-3,Salt,GROCERY,1,5.00,2026-11-01,COMPLETED"));

        assertEquals(3, r.getValidRows());
        assertEquals(1, r.getDuplicateRows());
        assertEquals(3500, r.getTotalRevenuePaise());
    }

    @Test
    void revenueIsExactToThePaisa() throws IOException {
        SalesReport r = run(csv(
                "O1,S01,SKU-1,Milk,GROCERY,3,19.99,2026-11-01,COMPLETED",   // 59.97
                "O2,S01,SKU-2,Bread,GROCERY,1,4.35,2026-11-01,COMPLETED",   //  4.35
                "O3,S01,SKU-3,Pad,STATIONERY,1,1.00,2026-11-01,COMPLETED"));

        assertEquals(5997 + 435 + 100, r.getTotalRevenuePaise());
    }

    @Test
    void largeTotalsDoNotOverflow() throws IOException {
        SalesReport r = run(csv(
                "O1,S01,SKU-1,Server,ELECTRONICS,50000,99999.00,2026-11-01,COMPLETED",   // Rs 4,999,950,000
                "O2,S01,SKU-2,Pad,STATIONERY,1,1.00,2026-11-01,COMPLETED"));

        assertEquals(499_995_000_000L + 100, r.getTotalRevenuePaise());
        assertEquals(499_995_000_000L, r.revenueFor("S01", "ELECTRONICS"));
    }

    @Test
    void revenueIsGroupedByStoreAndCategory() throws IOException {
        SalesReport r = run(csv(
                "O1,S01,SKU-1,Milk,GROCERY,1,10.00,2026-11-01,COMPLETED",
                "O2,S01,SKU-2,Eggs,GROCERY,1,20.00,2026-11-01,COMPLETED",
                "O3,S02,SKU-1,Milk,GROCERY,1,10.00,2026-11-01,COMPLETED",
                "O4,S01,SKU-9,Pad,STATIONERY,1,1.00,2026-11-01,COMPLETED"));

        assertEquals(3000, r.revenueFor("S01", "GROCERY"));
        assertEquals(1000, r.revenueFor("S02", "GROCERY"));
        assertEquals(3, r.getRevenueByStoreCategory().size());
    }

    @Test
    void topSkusAreBestSellersFirst_tiesBySkuAscending() throws IOException {
        SalesReport r = run(csv(
                "O1,S01,SKU-A,A,TOYS,1,1.00,2026-11-01,COMPLETED",
                "O2,S01,SKU-B,B,TOYS,9,1.00,2026-11-01,COMPLETED",
                "O3,S01,SKU-C,C,TOYS,5,1.00,2026-11-01,COMPLETED",
                "O4,S01,SKU-D,D,TOYS,5,1.00,2026-11-01,COMPLETED",
                "O5,S01,SKU-E,E,TOYS,2,1.00,2026-11-01,COMPLETED"));

        assertEquals(List.of("SKU-B", "SKU-C", "SKU-D"), List.copyOf(r.getTopSkusByQuantity().keySet()));
        assertEquals(9L, r.getTopSkusByQuantity().get("SKU-B"));
    }

    @Test
    void malformedRowsAreSkippedAndCounted_notFatal() throws IOException {
        Path file = csv(
                "O1,S01,SKU-1,Pen,STATIONERY,two,10.00,2026-11-01,COMPLETED",   // bad quantity
                "O2,S01,SKU-2,Pad",                                            // missing columns
                "O3,S01,SKU-3,Ink,STATIONERY,1,abc,2026-11-01,COMPLETED",       // bad price
                "O4,S01,SKU-4,Box,STATIONERY,1,10.00,2026-11-01,COMPLETED");

        SalesReport r = assertDoesNotThrow(() -> run(file));
        assertEquals(3, r.getInvalidRows());
        assertEquals(1, r.getValidRows());
    }

    @Test
    void separateRunsDoNotShareState() throws IOException {
        Path file = csv(
                "O1,S01,SKU-1,Pen,STATIONERY,4,10.00,2026-11-01,COMPLETED",
                "O2,S01,SKU-2,Pad,STATIONERY,1,10.00,2026-11-01,COMPLETED");

        run(file);
        SalesReport second = run(file);

        assertEquals(4L, second.getTopSkusByQuantity().get("SKU-1"));
    }

    // ---------- end-to-end on the sample file (expected values worked out by hand) ----------

    @Test
    void sampleFileProducesTheExpectedReport() throws IOException {
        SalesReport r = new SalesReportProcessor().process(SalesReportApp.SAMPLE_FILE, 3);

        assertEquals(10, r.getValidRows());
        assertEquals(1, r.getCancelledRows());
        assertEquals(1, r.getDuplicateRows());
        assertEquals(2, r.getInvalidRows());
        assertEquals(73066, r.getTotalRevenuePaise());                 // Rs 730.66

        assertEquals(46116L, r.getRevenueByStore().get("S01"));
        assertEquals(14655L, r.getRevenueByStore().get("S02"));
        assertEquals(12295L, r.getRevenueByStore().get("S03"));

        assertEquals(9477, r.revenueFor("S01", "GROCERY"));
        assertEquals(34999, r.revenueFor("S01", "ELECTRONICS"));
        assertEquals(9995, r.revenueFor("S03", "ELECTRONICS"));

        assertEquals(List.of("SKU-600", "SKU-100", "SKU-200"), List.copyOf(r.getTopSkusByQuantity().keySet()));
        assertEquals(22L, r.getTopSkusByQuantity().get("SKU-600"));
    }
}
