# Spoilers: hints and solutions

Try the exercise first. The sections go from hints to full answers.

---

## Part 2: Bug hints (read one at a time)

1. Count the rows the loop visits.
2. What does `String.split(",")` do to `"Bread, Whole Wheat"`?
3. How are two `String`s compared in Java?
4. What exactly identifies a *repeated* line?
5. What is `(int) (19.99 * 100)`?
6. What is the largest value an `int` can hold?
7. What does `HashMap` need from a key class to find an equal key?
8. Which way does `Map.Entry.comparingByValue()` sort? What about ties?
9. What happens to the whole job when `Integer.parseInt("two")` runs?
10. Where does `skuQuantity` live, and what happens on the second call?

---

## Part 2: The bugs (full answers)

| # | Where | Bug | Symptom | Fix |
|---|---|---|---|---|
| 1 | loop | `i < lines.size() - 1` | The last data row is silently dropped | `i < lines.size()` (or stream the lines and skip only the header) |
| 2 | `line.split(",")` | Doesn't respect quotes | `"Bread, Whole Wheat"` shifts every column, so the row is mis-parsed or crashes | A quote-aware parser (state machine over the characters, handling `""`), or OpenCSV / Commons CSV |
| 3 | `r.getStatus() == "CANCELLED"` | Reference comparison | Cancelled orders are counted as revenue | `"CANCELLED".equals(r.getStatus())`, or better an enum |
| 4 | `seenOrders.add(r.getOrderId())` | Key is too coarse | The 2nd, 3rd... lines of every multi-item order are thrown away as "duplicates" | Key on `orderId + "|" + sku` (or a record key) |
| 5 | `(int) (unitPrice * 100)` | `double` → `int` cast truncates | `19.99` becomes 1998 paise, so revenue is a few paise short on many lines | Parse to `BigDecimal` and use `movePointRight(2).longValueExact()`, or parse the string as rupees and paise; never use `double` for money |
| 6 | `int totalRevenue`, `int linePaise` | `int` overflow (max ~Rs 2.1 crore in paise) | Totals wrap negative on big files | `long` (or `Math.addExact` / `Math.multiplyExact` to fail loudly) |
| 7 | `StoreCategoryKey` | No `equals`/`hashCode` | One map entry per row instead of per store and category; `revenueFor()` always returns 0 | Implement both, or make it a `record StoreCategoryKey(String storeId, String category)` |
| 8 | top-N sort | Ascending order; no tie-break | Shows the *worst* sellers, in an unstable order | `comparingByValue(Comparator.reverseOrder()).thenComparing(Map.Entry.comparingByKey())` |
| 9 | `Integer.parseInt` / `Double.parseDouble` | Exceptions not handled | One bad row (`two`) crashes the whole job, so nothing is reported | Wrap the parse of each row in try/catch: count `invalid++`, log the line number, continue |
| 10 | `private static Map skuQuantity` | Shared mutable static state | The second run (or a second test) double-counts SKUs; not thread-safe | Make it a local variable inside `process()` |

**Also worth saying out loud (smells, not test failures):**
- `Files.readAllLines` loads the whole file into memory. That's Part 3.
- `isBlank()` lines are skipped without being counted. Is that intended? Ask.
- `productName` and `orderDate` are parsed but unused. Fine for now; `orderDate` is needed for the date filter.
- `status` should be an enum. An unknown status is currently treated as COMPLETED.

Expected sample output after the fixes: valid 10, cancelled 1, duplicate 1, invalid 2, total **Rs 730.66**;
S01 461.16, S02 146.55, S03 122.95; top SKUs SKU-600 (22), SKU-100 (8), SKU-200 (8).

---

## Part 3: Performance

- **Stream the file** instead of `readAllLines`:
  ```java
  try (BufferedReader br = Files.newBufferedReader(path)) {
      br.readLine();                         // header
      String line; long lineNo = 1;
      while ((line = br.readLine()) != null) { lineNo++; ... }
  }
  ```
  or `try (Stream<String> lines = Files.lines(path)) { ... }`. Memory then stays flat regardless of file size.
  Always use try-with-resources so the file handle is closed.
- **Cheaper parsing:** a hand-written single-pass parser (one `StringBuilder` reused per line) beats
  regex and `split`. Parse money directly from the string into a `long` of paise, which avoids `BigDecimal`
  allocation per line in hot loops.
- **Fewer objects:** aggregate straight from the parsed fields; build a `SalesRecord` only if something needs it.
- **Duplicate set memory (the Level 2 answer):** a `HashSet` of every `orderId|sku` grows with the file.
  On the 2M-row file, streaming alone completes at `-Xmx192m` but still fails at `-Xmx128m` because of this set. Options: assume the input
  is sorted by order and keep only the current order's lines; store a 64-bit hash instead of the string
  (and accept a tiny collision risk); or dedupe upstream / in the database.
- **Measure:** time it with `System.nanoTime()`, run it a few times (JIT warm-up), and watch the heap with
  `-Xmx256m` to prove streaming works. JMH if they want rigour.

---

## Part 4: A refactoring that works well

```
SalesReportApp
   └── SalesReportProcessor (orchestrates only)
         ├── CsvLineParser           → Optional<SalesRecord> / ParseResult  (single responsibility, unit-testable)
         ├── List<RecordFilter>      → CancelledFilter, DuplicateFilter     (Strategy / Chain of Responsibility)
         ├── SalesAggregator         → holds maps, accept(record), toReport()
         └── ReportWriter (Strategy) → ConsoleReportWriter, CsvReportWriter, JsonReportWriter
ParserFactory.forHeader(headerLine) → V1Parser / V2Parser (with discount)   (Factory)
```

- `RecordFilter { boolean accept(SalesRecord r); String rejectReason(); }` lets you add rules without editing the loop (Open/Closed).
- `SalesAggregator` with a `merge(SalesAggregator other)` method also makes Part 5 easy.
- Where **not** to add a pattern: `SalesRecord` should just be a `record`, and the report a plain value object.

---

## Part 5: Parallel version (outline)

**Option A: batches and per-worker aggregators (simplest to get right)**
```java
ExecutorService pool = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
List<Future<SalesAggregator>> futures = new ArrayList<>();
try (BufferedReader br = Files.newBufferedReader(path)) {
    br.readLine();
    List<String> batch = new ArrayList<>(10_000);
    String line;
    while ((line = br.readLine()) != null) {
        batch.add(line);
        if (batch.size() == 10_000) { futures.add(pool.submit(task(batch))); batch = new ArrayList<>(10_000); }
    }
    if (!batch.isEmpty()) futures.add(pool.submit(task(batch)));
}
SalesAggregator total = new SalesAggregator();
for (Future<SalesAggregator> f : futures) total.merge(f.get());   // no shared mutable state
pool.shutdown();
```
- Each task parses and aggregates into its **own** `SalesAggregator`, so it needs no locks. The results are merged at the end.
- **Duplicates across batches:** a shared `ConcurrentHashMap.newKeySet()`, where `add()` is atomic and only the
  first thread wins. Or partition the work by `hash(orderId)` so all lines of one order go to the same worker.
- **Backpressure:** an unbounded number of submitted batches can still use too much memory. Use a bounded
  `ArrayBlockingQueue` (producer-consumer) or a `Semaphore` limiting in-flight batches.

**Option B: producer-consumer** with `BlockingQueue<List<String>>`, N consumers, and a "poison pill" to stop them.

**Talking points:** reading from disk is I/O-bound but parsing is CPU-bound, so about #cores workers is right.
Results must equal the single-threaded run, so assert that in a test. The top-N tie-break makes the output deterministic.
Virtual threads (Java 21) help I/O waits, not CPU-bound parsing.
