# Pair Programming Practice: Store Sales Report (CSV processing)

A practice codebase modelled on what candidates report from Target India's pair programming round:
*"a shared repo that reads a large CSV file and processes it. Explain the logic, fix bugs, optimise it
(reduce turnaround time), apply design patterns, add asynchronous reading."*

Treat it like the real round: **think out loud**, explain before you change, and keep the code compiling.
Do not open `HINTS_AND_SOLUTIONS.md` until you are done (or stuck for 10+ minutes).

---

## The scenario

Every night each store uploads its sales lines, and a job merges them into one CSV. Merchandising
uses the report to see revenue per store, revenue per store and category, and the best-selling SKUs.
The job is slow on the full file, and the numbers it reports "look off". You've been asked to fix it.

## Input format

```
order_id,store_id,sku,product_name,category,quantity,unit_price,order_date,status
O1001,S01,SKU-200,"Bread, Whole Wheat",GROCERY,2,4.35,2026-11-01,COMPLETED
```

- The first line is a header.
- A field may be wrapped in double quotes. Inside quotes, a comma is part of the value and `""` means one `"`.
- `unit_price` is in rupees with up to 2 decimals. `quantity` is a whole number.
- `status` is `COMPLETED` or `CANCELLED`.

## Business rules (the expected behaviour)

1. Every data row in the file is considered.
2. `CANCELLED` lines are counted in `cancelledRows` and excluded from all revenue and quantity figures.
3. One order can have many lines (one per SKU). Upstream retries can repeat the **same order line**
   (same `order_id` + `sku`). Count it once and add the repeats to `duplicateRows`.
4. A row that can't be parsed (missing columns, bad number) is skipped and counted in `invalidRows`.
   **One bad row must never stop the job.**
5. Line revenue = `quantity × unit_price`, **exact to the paisa**. Totals can be very large.
6. The report contains: total revenue, revenue per store, revenue per store and category, and the top N
   SKUs by quantity sold (highest first; ties broken by SKU ascending).
7. Processing one file must not affect processing another.

## Code map

| File | Role |
|---|---|
| `SalesReportApp` | `main`: runs the job on a file and prints the report and timing |
| `SalesReportProcessor` | Reads the CSV and aggregates (most of the logic) |
| `SalesRecord` | One parsed line |
| `StoreCategoryKey` | Key for grouping revenue by store and category |
| `SalesReport` | The result |
| `ReportPrinter` | Console output |
| `SalesDataGenerator` | Makes a big test file (no bugs planted here) |
| `data/sales_sample.csv` | Small sample with every edge case |
| `src/test/.../SalesReportProcessorTest` | Checks that fail until the bugs are fixed |

## How to run (IntelliJ)

- **App:** run `SalesReportApp.main()` with no arguments to use the sample file.
- **Tests:** right-click `SalesReportProcessorTest` → Run. Most tests fail on the starting code.
- **Big file:** run `SalesDataGenerator.main()` (2M rows, ~150 MB in `target/`), then run
  `SalesReportApp` with program arguments `target/sales_large.csv 5`.
  To feel the memory problem, add VM option `-Xmx192m`: reading the whole file runs out of memory.

---

## The round: tasks in the order an interviewer would ask

Time-box each part. The times add up to a ~90 minute round. Do as much as you can, in order.

### Part 1: Understand (10 min)
Before touching anything, explain out loud:
- What does `process()` do, step by step?
- What would happen with a 5 GB file?
- Which parts would be hard to unit test, and why?

### Part 2: Fix the bugs (30 min)
Run the sample and the tests. **There are at least 9 bugs** (correctness and robustness) in
`SalesReportProcessor` and `StoreCategoryKey`. For each one:
1. State the symptom and the rule it breaks.
2. Make the smallest fix.
3. Re-run the tests.

Goal: every test in `SalesReportProcessorTest` passes, and the sample report shows total `Rs 730.66`.

### Part 3: Make it faster and lighter (15 min)
Generate the big file and time the job.
- The job must handle files much larger than the heap. Fix how the file is read, so it completes with `-Xmx192m`.
- **Level 2:** make it complete with `-Xmx128m`. Streaming alone isn't enough here. Find what else grows with the file.
- Find other avoidable cost per line (object creation, parsing, map work) and reduce it.
- Report before/after timings and memory.

### Part 4: Clean it up with design patterns (15 min)
`process()` reads, parses, validates, filters and aggregates in one method. Refactor so that:
- **Parsing** is its own class (e.g. `CsvLineParser` → `SalesRecord`), testable on its own.
- **Validation and filtering rules** are pluggable (e.g. Strategy or Chain of Responsibility: not cancelled,
  not a duplicate, valid quantity...), so a new rule doesn't mean editing the loop.
- **Output** can be console, CSV or JSON without changing the processor (Strategy: `ReportWriter`).
- Optional: a Factory that picks the parser by file version, e.g. when a v2 file adds a `discount` column.

Be ready to say *why* each pattern fits, and where you'd **not** add one.

### Part 5: Asynchronous / parallel processing (15 min)
- Read the file on one thread while worker threads parse and aggregate
  (producer-consumer with a `BlockingQueue`, or batches submitted to an `ExecutorService` / `CompletableFuture`).
- Results must match the single-threaded version exactly, including duplicate detection across threads.
- Explain the thread-safety choices: per-worker maps merged at the end vs. `ConcurrentHashMap` / `LongAdder`.
- Be ready to discuss: is this CPU-bound or I/O-bound? How many threads, and why? What about backpressure?

### Part 6: Extras (if time remains, or as follow-up questions)
- Add a feature: only include orders between two dates (`--from 2026-11-01 --to 2026-11-15`).
- Write unit tests for your new parser (quotes, escaped quotes, empty fields, trailing comma).
- How would this run in production? (Spring Batch chunking, storage in S3/GCS, a Kafka stream instead of
  a nightly file, idempotent re-runs, a dead-letter file for invalid rows, metrics and alerts.)

---

## How you're being evaluated (what interviewers look for)

- You explain your reasoning before typing, and you ask clarifying questions.
- You find bugs systematically: reproduce first, write a test, then fix.
- Small, safe changes. The code compiles between steps.
- Sensible trade-offs, e.g. a hand-written CSV parser vs. a library (OpenCSV / Commons CSV).
- Clean naming and structure, and you leave tests behind.
