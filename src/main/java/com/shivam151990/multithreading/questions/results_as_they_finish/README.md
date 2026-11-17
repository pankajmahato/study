Results As They Finish

A report page runs 10 database queries of different lengths and shows each result the moment it is ready.

Requirements

1. Run 10 queries on a pool of 3 workers. Query number N takes a simulated N × 200 ms, submitted in reverse order (slowest first).
2. Print each result as soon as it completes, not in submission order.
3. Stop after the first 5 results and cancel whatever is still running or waiting.
4. Report how many queries were cancelled.

Check: the output order is by completion, and no query prints after the fifth.