package com.shivam151990.pair_programming.sales_report;

/**
 * Entry point.
 *
 * Usage: SalesReportApp [csvPath] [topN]
 * Default: the small sample file, top 3 SKUs.
 * Working directory must be the project root (IntelliJ default).
 */
public class SalesReportApp {

    static final String SAMPLE_FILE =
//            "src/main/java/com/shivam151990/pair_programming/sales_report/data/sales_sample.csv";
            "target/sales_large.csv";

    public static void main(String[] args) throws Exception {
        String path = args.length > 0 ? args[0] : SAMPLE_FILE;
        int topN = args.length > 1 ? Integer.parseInt(args[1]) : 3;

        long start = System.nanoTime();
        SalesReport report = new SalesReportProcessor().process(path, topN);
        long tookMs = (System.nanoTime() - start) / 1_000_000;

        new ReportPrinter().print(report);

        Runtime rt = Runtime.getRuntime();
        long usedMb = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
        System.out.println("\nProcessed " + path + " in " + tookMs + " ms, heap used ~" + usedMb + " MB");
    }
}
