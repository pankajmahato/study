# Cisco LeetCode problem lists in scraped GitHub company-wise repos

All data below was pulled on 2026-11-23 directly from raw.githubusercontent.com and the GitHub REST API (commit history per path). Every row of every Cisco file was extracted; full tables are at the end of this file, under the "Which problems appear across multiple sources" question.

Source abbreviations used in the tables:
- **L** = liquidslr/leetcode-company-wise-problems, Cisco folder, snapshot committed 2026-10-21 ("Update Problem [Oct 20]")
- **S** = snehasishroy/leetcode-companywise-interview-questions, `cisco/` folder, last commit 2026-08-15 ("Update problems as of 12 July")
- **K** = krishnadey30/LeetCode-Questions-CompanyWise, `cisco_*.csv`, data added 2020-08-11 (headers-only change 2023-04-01)
- **H** = hxu296/leetcode-company-wise-problems-2022, `companies/Cisco.csv`, committed 2022-05-10

## What does liquidslr/leetcode-company-wise-problems list for Cisco in each time bucket?

### Takeaway
In the latest snapshot (commit 2026-10-21), the Cisco "Thirty Days" file is **empty**. "Three Months" has 1 problem (LRU Cache), "Six Months" has 4, "More Than Six Months" has 58, and "All" has 77. The recent buckets are very thin, so Cisco's LeetCode tag gets little recent traffic. The older snapshots show which problems were "recent" at earlier points.

### Cited Findings
- Latest commit touching `Cisco/` is 2b71796 on 2026-10-21T01:30:33Z, "Update Problem [Oct 20]". Earlier commits touching Cisco: 2026-08-16 ("Update Problems [16 Aug]"), 2025-06-20, 2025-06-01, 2025-05-13, 2025-04-11, 2025-03-21, 2025-03-07, 2025-02-14 ("Update Problems and add tags"). Repo pushed_at is 2026-10-21. — [GitHub API commits?path=Cisco](https://api.github.com/repos/liquidslr/leetcode-company-wise-problems/commits?path=Cisco)
- **1. Thirty Days.csv (Oct 2026): 0 rows (header only).** — [raw](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/1.%20Thirty%20Days.csv)
- **2. Three Months.csv (Oct 2026): 1 row.** LRU Cache (146, Medium, freq 100.0). — [raw](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/2.%20Three%20Months.csv)
- **3. Six Months.csv (Oct 2026): 4 rows.** LRU Cache (146, Medium, 100.0); Shortest Path in a Grid with Obstacles Elimination (1293, Hard, 87.8); Contiguous Array (525, Medium, 87.8); Container With Most Water (11, Medium, 87.8). — [raw](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/3.%20Six%20Months.csv)
- **4. More Than Six Months.csv (Oct 2026): 58 rows.** Top entries: Collect Coins in a Tree 100.0, Longest Palindromic Substring 91.4, House Robber 85.6, Word Search II 83.6, Implement Router 72.6, Power Grid Maintenance 72.6. The full list is in the tables at the end. — [raw](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/4.%20More%20Than%20Six%20Months.csv)
- **5. All.csv (Oct 2026): 77 rows.** The full list is in the tables at the end. — [raw](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/5.%20All.csv)
- The CSV columns are Difficulty, Title, Frequency, Acceptance Rate, Link, Topics. There is **no LeetCode number column**. The "Acceptance Rate" values look broken (for example 0.0048 for LRU Cache), so ignore them. — [raw All.csv](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/5.%20All.csv)
- **Earlier snapshot, 2026-08-16 (commit 03850eb):** Thirty Days was empty. Three Months had Shortest Path in a Grid with Obstacles Elimination (100.0) and Contiguous Array (100.0). Six Months had 3Sum, Shortest Path in a Grid with Obstacles Elimination, Contiguous Array and Two Sum (all 100.0). — [raw 3mo @03850eb](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/03850eb5d16892514491cf1381c32ec0330a2719/Cisco/2.%20Three%20Months.csv); [raw 6mo @03850eb](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/03850eb5d16892514491cf1381c32ec0330a2719/Cisco/3.%20Six%20Months.csv)
- **Earlier snapshot, 2025-06-20 (commit a0c0e0f):**
  - Thirty Days had 1 problem: Lucky Numbers in a Matrix (100.0).
  - Three Months had 8 problems: Implement Router 100.0, House Robber 79.5, Longest Palindromic Substring 73.1, Lucky Numbers in a Matrix 73.1, Rotate Image 64.1, Fizz Buzz 64.1, Longest Substring Without Repeating Characters 64.1, Linked List Cycle 64.1.
  - Six Months had 18 problems: Longest Palindromic Substring 100.0, House Robber 96.5, Implement Router 92.4, Lucky Numbers in a Matrix 87.4, Spiral Matrix 80.9, Fizz Buzz 76.8, Longest Substring Without Repeating Characters 71.8, Rotate Image 71.8, LRU Cache 65.3, Max Points on a Line 65.3, then eight problems at 56.2: Remove Duplicates from Sorted Array, Merge Sorted Array, Meeting Rooms II, Letter Combinations of a Phone Number, Permutation in String, Maximum Difference Between Increasing Elements, Merge Intervals, Linked List Cycle.
  - — [raw 30d @a0c0e0f](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/a0c0e0fbe798c03e5bb4c46fe9a8573ae4645c39/Cisco/1.%20Thirty%20Days.csv); [raw 3mo @a0c0e0f](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/a0c0e0fbe798c03e5bb4c46fe9a8573ae4645c39/Cisco/2.%20Three%20Months.csv); [raw 6mo @a0c0e0f](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/a0c0e0fbe798c03e5bb4c46fe9a8573ae4645c39/Cisco/3.%20Six%20Months.csv)

### Inferences
- The buckets are presumably relative to the scrape date, so the Oct 2026 snapshot's "last 6 months" covers about late Apr to Oct 2026. Only 4 problems were reported in that window, and none in the last 30 days.
- The "recent" set has changed over time:
  - mid-2025: Implement Router, Lucky Numbers in a Matrix, House Robber, Longest Palindromic Substring, among others
  - mid-2026: Shortest Path in a Grid with Obstacles Elimination, Contiguous Array, 3Sum, Two Sum
  - Oct 2026: LRU Cache, Container With Most Water, plus the two problems carried over from mid-2026
- Frequency is a relative score within each bucket (the top item = 100). With 1 to 4 items in a bucket, 100 means very little in absolute terms.
- LeetCode numbers for liquidslr rows were matched by title against snehasishroy and krishnadey30, which carry an ID column. Seven titles exist only in liquidslr: 981, 127, 540, 646, 787, 2622, 743. Their numbers come from general knowledge and are marked with `*` in the tables.

### Gaps
- The repo does not record the exact scrape date or the exact window that "Thirty Days" covers. The dates above are commit dates.
- Snapshots between 2025-02 and 2025-06 were not fetched. Only 2025-06-20, 2026-08-16 and 2026-10-21 were compared.

## What do other scraped repos list for Cisco, and when were they last updated?

### Takeaway
snehasishroy (Aug 2026 commit, data labelled "as of 12 July" 2026) has 5 buckets with 1/2/3/76/84 rows and includes LeetCode IDs. Its recent buckets match liquidslr's 2026-08-16 snapshot, so it likely uses the same or a similar scrape. krishnadey30 (2020 data) has 25/37/68/68 rows in its 6mo/1y/2y/all-time files. hxu296 (May 2022) has 24 problems with an occurrence count.

### Cited Findings
- **snehasishroy/leetcode-companywise-interview-questions**
  - The `cisco/` folder has all.csv, more-than-six-months.csv, six-months.csv, three-months.csv and thirty-days.csv.
  - Commits touching `cisco/`: 2026-08-15 ("Update problems as of 12 July"), 2026-05-24, 2026-02-21, 2025-11-23, 2025-07-12.
  - Columns: ID, URL, Title, Difficulty, Acceptance %, Frequency %.
  - — [GitHub API commits?path=cisco](https://api.github.com/repos/snehasishroy/leetcode-companywise-interview-questions/commits?path=cisco)
  - thirty-days (1 row): 1293 Shortest Path in a Grid with Obstacles Elimination, Hard, 100.0%. — [raw](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/thirty-days.csv)
  - three-months (2 rows): 1293 Shortest Path in a Grid with Obstacles Elimination (Hard, 100%); 525 Contiguous Array (Medium, 100%). — [raw](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/three-months.csv)
  - six-months (3 rows): 15 3Sum (Medium, 100%); 1293 Shortest Path in a Grid with Obstacles Elimination (Hard, 100%); 525 Contiguous Array (Medium, 100%). — [raw](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/six-months.csv)
  - more-than-six-months: 76 rows. all: 84 rows. Both appear in full in the consolidated table at the end. — [raw >6mo](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/more-than-six-months.csv); [raw all](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/all.csv)
  - Problems only in snehasishroy: 647, 2719, 1606, 136, 2986 (Find Third Transaction, a SQL problem), 55, 653, 230, 197 (Rising Temperature, SQL), 560. — [raw all](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/all.csv)
- **krishnadey30/LeetCode-Questions-CompanyWise**
  - The `cisco_*.csv` files were added on 2020-08-11 ("Adds all question csvs"). The only later change was a header-row addition on 2023-04-01 (PR #54). — [GitHub API commits](https://api.github.com/repos/krishnadey30/LeetCode-Questions-CompanyWise/commits?path=cisco_alltime.csv)
  - Row counts:
    - [cisco_6months.csv](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_6months.csv): 25
    - [cisco_1year.csv](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_1year.csv): 37
    - [cisco_2year.csv](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_2year.csv): 68
    - [cisco_alltime.csv](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_alltime.csv): 68
  - Columns: ID, Title, Acceptance, Difficulty, Frequency. Frequency is a raw fraction; the tables show it × 100.
  - Top of 6 months (about Feb to Aug 2020): 1290 Convert Binary Number in a Linked List to Integer, 1235 Maximum Profit in Job Scheduling, 909 Snakes and Ladders, 394 Decode String, 91 Decode Ways.
  - Top of all-time: 206 Reverse Linked List, 1 Two Sum, 1235, 56 Merge Intervals, 146 LRU Cache.
  - — [raw 6months](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_6months.csv); [raw alltime](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_alltime.csv)
- **hxu296/leetcode-company-wise-problems-2022**
  - The README says the lists were "updated as of May, 2022". `companies/Cisco.csv` was committed 2022-05-10 and the repo was last pushed 2024-07-16.
  - Columns: problem_link, problem_name, num_occur. There are no time buckets, no difficulty and no IDs.
  - 24 rows. Top by num_occur: Word Search II 16, Rotate Image 16, Expressive Words 11, Maximum Subarray 11, Decode Ways 9, Validate IP Address 8, Decode String 8.
  - — [raw Cisco.csv](https://raw.githubusercontent.com/hxu296/leetcode-company-wise-problems-2022/main/companies/Cisco.csv); [README](https://raw.githubusercontent.com/hxu296/leetcode-company-wise-problems-2022/main/README.md)
- **Newer 2024–2026 repos found by GitHub search**
  - [ayush-that/codejeet](https://github.com/ayush-that/codejeet) (pushed 2026-11-16) describes itself as "15K+ Company-wise LeetCode Interview Questions". Its Cisco content is blog-style markdown, such as `content/blog/cisco-array-interview-questions.md`, not a raw bucketed CSV.
  - [nishant-Tiwari24/company-wise-dsa](https://github.com/nishant-Tiwari24/company-wise-dsa) (pushed 2026-11-11): its git tree had no path containing "cisco".
  - Many small forks and mirrors were also updated in Nov 2026, for example prasanaks/LeetCode-Questions-CompanyWise and Chetan-Chandra/leetcode-company-wise-problems.
  - — [GitHub search API](https://api.github.com/search/repositories?q=leetcode+company+wise+in:name,description&sort=updated)

### Inferences
- snehasishroy's 30d/3mo/6mo buckets match liquidslr's 2026-08-16 snapshot exactly, apart from Two Sum in liquidslr's 6-month file. So the two are not independent sources for recent data.
- The forks and the codejeet-style sites appear to repackage liquidslr or snehasishroy data. None of them is a newer independent scrape.
- Order of freshness for the Cisco data: liquidslr (Oct 2026) > snehasishroy (Jul/Aug 2026) > hxu296 (May 2022) > krishnadey30 (Aug 2020).
- Difficulty labels changed over time. For example, House Robber and Maximum Subarray are "Easy" in the 2020 krishnadey30 data and "Medium" in the 2026 data.

### Gaps
- codejeet's underlying Cisco data file and its snapshot date were not checked.
- Hundreds of minor forks were not checked individually.
- LeetCode's own company-tag API returned 403 to unauthenticated curl, so the lists could not be checked against LeetCode directly.

## When was each repo's Cisco data last updated?

### Takeaway
liquidslr: 2026-10-21. snehasishroy: 2026-08-15 (data labelled "as of 12 July"). hxu296: 2022-05-10. krishnadey30: 2020-08-11 (data). Only the first two describe anything close to "recent".

### Cited Findings
- liquidslr `Cisco/`: 2026-10-21T01:30:33Z — [API](https://api.github.com/repos/liquidslr/leetcode-company-wise-problems/commits?path=Cisco)
- snehasishroy `cisco/`: 2026-08-15T18:42Z, message "Update problems as of 12 July" — [API](https://api.github.com/repos/snehasishroy/leetcode-companywise-interview-questions/commits?path=cisco)
- hxu296 `companies/Cisco.csv`: 2022-05-10T14:53:38Z — [API](https://api.github.com/repos/hxu296/leetcode-company-wise-problems-2022/commits?path=companies/Cisco.csv)
- krishnadey30 `cisco_alltime.csv`: data added 2020-08-11T14:58:09Z; header-only commit 2023-04-01 — [API](https://api.github.com/repos/krishnadey30/LeetCode-Questions-CompanyWise/commits?path=cisco_alltime.csv)

### Inferences
- In krishnadey30, "6 months" roughly means early to mid 2020, "1 year" roughly 2019–2020, and "2 years" roughly 2018–2020.

### Gaps
- The actual scrape dates may come before the commit dates. snehasishroy says "12 July" but committed on 15 Aug.

## Which problems appear across multiple sources / buckets (most consistently asked)?

### Takeaway
There are 134 unique problems across all four repos. Ten problems appear in all four repos, from 2020 through 2026: House Robber, Word Search II, Rotate Image, Maximum Subarray, Valid Parentheses, Decode String, Merge Intervals, Group Anagrams, Best Time to Buy and Sell Stock and 3Sum. The most recent signals (2026 recent buckets) are LRU Cache, Shortest Path in a Grid with Obstacles Elimination, Contiguous Array, Container With Most Water, 3Sum and Two Sum.

### Cited Findings
- Counts come from the files linked above: liquidslr (5 files), snehasishroy (5 files), krishnadey30 (4 files) and hxu296 (1 file).
- Fresh in the Oct 2026 data and long-standing across repos: LRU Cache (146) is in 3 repos and is the only problem in liquidslr's 3-month bucket. — [L 3mo](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/2.%20Three%20Months.csv); [K alltime](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_alltime.csv)
- Problems that appear only in 2025–2026 data and are new LeetCode problems, so they are probably from Cisco OAs: Collect Coins in a Tree (2603), Implement Router (3508), Power Grid Maintenance (3607), Minimum Sensors to Cover Grid (3648), Find the Largest Area of Square Inside Two Rectangles (3047), Sum of k-Mirror Numbers (2081), Minimum Cost to Make Array Equal (2448), Number of Valid Words in a Sentence (2047), Number of Equal Count Substrings (2067). — [L all](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/5.%20All.csv); [S all](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/all.csv)

### Inferences
- If the report needs a recency-ordered study list, a reasonable order is:
  1. 2026 recent buckets: 146, 1293, 525, 11, 15, 1
  2. Mid-2025 recent buckets: 3508, 1380, 198, 5, 48, 412, 3, 141, 54, 149, and others
  3. High-frequency problems in more than 6 months / all: 2603, 212, 3607, 1443, 498, 72
  4. Long-standing classics across repos: 206, 1, 56, 2, 20, 53
- Problems that appear only in 2020 krishnadey30 data are weak current signals: 1235, 246/247, 450, 739, 905, 468 and others.

### Gaps
- None of the repos says how many reports a given frequency value represents.

### Full data tables

Column key:
- L30, L3m, L6m, L>6m, Lall = liquidslr Oct-2026 buckets (relative frequency, 0–100)
- S30, S3m, S6m, S>6m, Sall = snehasishroy Jul/Aug-2026 buckets (Frequency %)
- K6m, K1y, K2y, Kall = krishnadey30 2020 (raw frequency × 100)
- H = hxu296 May-2022 num_occur
- #repos = number of the 4 repos the problem appears in
- `*` on an LC # or difficulty means it was not present in any source and comes from general knowledge.

Source file URL for each column:
- L30: https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/1.%20Thirty%20Days.csv
- L3m: https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/2.%20Three%20Months.csv
- L6m: https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/3.%20Six%20Months.csv
- L>6m: https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/4.%20More%20Than%20Six%20Months.csv
- Lall: https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/5.%20All.csv
- S30: https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/thirty-days.csv
- S3m: https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/three-months.csv
- S6m: https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/six-months.csv
- S>6m: https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/more-than-six-months.csv
- Sall: https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/all.csv
- K6m: https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_6months.csv
- K1y: https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_1year.csv
- K2y: https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_2year.csv
- Kall: https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_alltime.csv
- H: https://raw.githubusercontent.com/hxu296/leetcode-company-wise-problems-2022/main/companies/Cisco.csv

Rows are sorted by number of repos, then by most recent bucket.

| LC # | Title | Diff | L30 | L3m | L6m | L>6m | Lall | S30 | S3m | S6m | S>6m | Sall | K6m | K1y | K2y | Kall | H | #repos |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| 198 | House Robber | Medium |  |  |  | 85.6 | 85.2 |  |  |  | 100.0% | 100.0% | 3.3% | 7.3% | 7.3% | 12.7% | 6 | 4 |
| 212 | Word Search II | Hard |  |  |  | 83.6 | 84.2 |  |  |  | 87.5% | 87.5% | 1.0% | 1.0% | 1.0% | 2.2% | 16 | 4 |
| 48 | Rotate Image | Medium |  |  |  | 70.7 | 70.0 |  |  |  | 87.5% | 87.5% | 1.1% | 1.1% | 4.5% | 22.3% | 16 | 4 |
| 53 | Maximum Subarray | Medium |  |  |  | 60.4 | 62.6 |  |  |  | 62.5% | 62.5% | 1.9% | 2.6% | 5.3% | 11.5% | 11 | 4 |
| 20 | Valid Parentheses | Easy |  |  |  | 56.7 | 55.7 |  |  |  | 62.5% | 62.5% | 0.2% | 0.5% | 3.6% | 9.3% | 5 | 4 |
| 394 | Decode String | Medium |  |  |  | 52.3 | 51.1 |  |  |  | 50.0% | 50.0% | 4.9% | 12.3% | 12.3% | 18.6% | 8 | 4 |
| 56 | Merge Intervals | Medium |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 50.0% | 2.2% | 5.4% | 11.8% | 35.1% | 2 | 4 |
| 49 | Group Anagrams | Medium |  |  |  | 38.5 | 45.3 |  |  |  | 50.0% | 37.5% | 0.9% | 0.9% | 0.9% | 0.9% | 2 | 4 |
| 121 | Best Time to Buy and Sell Stock | Easy |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 37.5% |  |  | 0.2% | 6.2% | 2 | 4 |
| 15 | 3Sum | Medium |  |  |  | 46.5 | 51.1 |  |  | 100.0% |  | 37.5% |  |  | 0.2% | 2.0% | 2 | 4 |
| 146 | LRU Cache | Medium |  | 100.0 | 100.0 | 60.4 | 67.8 |  |  |  | 62.5% | 62.5% |  | 1.8% | 7.1% | 28.8% |  | 3 |
| 5 | Longest Palindromic Substring | Medium |  |  |  | 91.4 | 91.2 |  |  |  | 100.0% | 100.0% | 1.4% | 5.5% | 6.7% | 17.0% |  | 3 |
| 3 | Longest Substring Without Repeating Characters | Medium |  |  |  | 70.7 | 71.9 |  |  |  | 75.0% | 62.5% | 0.3% | 3.8% | 14.5% | 23.4% |  | 3 |
| 1 | Two Sum | Easy |  |  |  | 52.3 | 55.7 |  |  |  | 50.0% | 50.0% | 0.5% | 3.4% | 8.7% | 47.4% |  | 3 |
| 54 | Spiral Matrix | Medium |  |  |  | 68.5 | 67.8 |  |  |  | 75.0% | 75.0% |  | 0.7% | 2.6% | 5.8% |  | 3 |
| 2 | Add Two Numbers | Medium |  |  |  | 52.3 | 51.1 |  |  |  | 62.5% | 62.5% |  | 0.2% | 3.4% | 23.4% |  | 3 |
| 88 | Merge Sorted Array | Easy |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 37.5% |  | 0.7% | 2.7% | 10.3% |  | 3 |
| 125 | Valid Palindrome | Easy |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 37.5% |  | 0.4% | 0.9% | 2.5% |  | 3 |
| 25 | Reverse Nodes in k-Group | Hard |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 37.5% |  | 2.3% | 4.0% | 11.8% |  | 3 |
| 207 | Course Schedule | Medium |  |  |  | 38.5 | 37.1 |  |  |  |  | 37.5% | 0.5% | 0.5% | 0.5% | 1.1% |  | 3 |
| 412 | Fizz Buzz | Easy |  |  |  | 63.5 | 62.6 |  |  |  | 75.0% | 75.0% |  |  | 0.7% | 1.6% |  | 3 |
| 141 | Linked List Cycle | Easy |  |  |  | 52.3 | 55.7 |  |  |  | 50.0% | 50.0% |  |  | 0.3% | 8.4% |  | 3 |
| 26 | Remove Duplicates from Sorted Array | Easy |  |  |  | 52.3 | 51.1 |  |  |  | 50.0% | 50.0% |  |  | 0.2% | 4.8% |  | 3 |
| 200 | Number of Islands | Medium |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 50.0% |  |  | 1.8% | 9.9% |  | 3 |
| 206 | Reverse Linked List | Easy |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 37.5% |  |  | 4.6% | 51.0% |  | 3 |
| 253 | Meeting Rooms II | Medium |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 37.5% |  |  | 1.8% | 3.2% |  | 3 |
| 17 | Letter Combinations of a Phone Number | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 50.0% | 37.5% |  |  | 0.4% | 2.7% |  | 3 |
| 151 | Reverse Words in a String | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 50.0% | 37.5% |  |  | 0.6% | 2.4% |  | 3 |
| 33 | Search in Rotated Sorted Array | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  | 2.0% | 5.0% |  | 3 |
| 2016 | Maximum Difference Between Increasing Elements | Easy |  |  |  | 46.5 | 45.3 |  |  |  | 62.5% | 62.5% |  |  |  |  | 6 | 3 |
| 1784 | Check if Binary String Has at Most One Segment of Ones | Easy |  |  |  |  | 65.4 |  |  |  | 37.5% | 62.5% |  |  |  |  | 1 | 3 |
| 1293 | Shortest Path in a Grid with Obstacles Elimination | Hard |  |  | 87.8 |  | 37.1 | 100.0% | 100.0% | 100.0% |  | 37.5% |  |  |  |  |  | 2 |
| 525 | Contiguous Array | Medium |  |  | 87.8 |  | 37.1 |  | 100.0% | 100.0% |  | 37.5% |  |  |  |  |  | 2 |
| 11 | Container With Most Water | Medium |  |  | 87.8 |  | 37.1 |  |  |  |  | 37.5% |  |  |  |  |  | 2 |
| 2603 | Collect Coins in a Tree | Hard |  |  |  | 100.0 | 100.0 |  |  |  | 100.0% | 100.0% |  |  |  |  |  | 2 |
| 3508 | Implement Router | Medium |  |  |  | 72.6 | 71.9 |  |  |  | 75.0% | 75.0% |  |  |  |  |  | 2 |
| 3607 | Power Grid Maintenance | Medium |  |  |  | 72.6 | 71.9 |  |  |  | 75.0% | 75.0% |  |  |  |  |  | 2 |
| 1380 | Lucky Numbers in a Matrix | Easy |  |  |  | 70.7 | 70.0 |  |  |  | 87.5% | 87.5% |  |  |  |  |  | 2 |
| 498 | Diagonal Traverse | Medium |  |  |  | 63.5 | 62.6 |  |  |  | 62.5% | 62.5% |  |  |  |  |  | 2 |
| 72 | Edit Distance | Medium |  |  |  | 60.4 | 59.5 |  |  |  | 62.5% | 62.5% |  |  |  |  |  | 2 |
| 1443 | Minimum Time to Collect All Apples in a Tree | Medium |  |  |  | 60.4 | 59.5 |  |  |  | 62.5% | 62.5% |  |  |  |  |  | 2 |
| 149 | Max Points on a Line | Hard |  |  |  | 52.3 | 51.1 |  |  |  | 50.0% | 50.0% |  |  |  |  |  | 2 |
| 202 | Happy Number | Easy |  |  |  | 52.3 | 51.1 |  |  |  | 50.0% | 50.0% |  |  |  |  |  | 2 |
| 486 | Predict the Winner | Medium |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 37.5% |  |  |  |  |  | 2 |
| 79 | Word Search | Medium |  |  |  | 46.5 | 45.3 |  |  |  | 50.0% | 37.5% |  |  |  |  |  | 2 |
| 283 | Move Zeroes | Easy |  |  |  | 38.5 | 37.1 |  |  |  | 50.0% | 37.5% |  |  |  |  |  | 2 |
| 128 | Longest Consecutive Sequence | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 50.0% | 37.5% |  |  |  |  |  | 2 |
| 567 | Permutation in String | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 287 | Find the Duplicate Number | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 380 | Insert Delete GetRandom O(1) | Medium |  |  |  | 38.5 | 45.3 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 84 | Largest Rectangle in Histogram | Hard |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 1047 | Remove All Adjacent Duplicates In String | Easy |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 81 | Search in Rotated Sorted Array II | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 75 | Sort Colors | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 50 | Pow(x, n) | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 273 | Integer to English Words | Hard |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 642 | Design Search Autocomplete System | Hard |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 236 | Lowest Common Ancestor of a Binary Tree | Medium |  |  |  | 38.5 | 45.3 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 1143 | Longest Common Subsequence | Medium |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 76 | Minimum Window Substring | Hard |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 312 | Burst Balloons | Hard |  |  |  | 38.5 | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 242 | Valid Anagram | Easy |  |  |  | 38.5 | 37.1 |  |  |  |  |  |  |  | 0.4% | 3.7% |  | 2 |
| 2081 | Sum of k-Mirror Numbers | Hard |  |  |  |  | 67.8 |  |  |  | 50.0% | 75.0% |  |  |  |  |  | 2 |
| 2448 | Minimum Cost to Make Array Equal | Hard |  |  |  |  | 67.8 |  |  |  | 50.0% | 75.0% |  |  |  |  |  | 2 |
| 2047 | Number of Valid Words in a Sentence | Easy |  |  |  |  | 65.4 |  |  |  | 50.0% | 75.0% |  |  |  |  |  | 2 |
| 2067 | Number of Equal Count Substrings | Medium |  |  |  |  | 65.4 |  |  |  | 37.5% | 62.5% |  |  |  |  |  | 2 |
| 3047 | Find the Largest Area of Square Inside Two Rectangles | Medium |  |  |  |  | 65.4 |  |  |  | 37.5% | 62.5% |  |  |  |  |  | 2 |
| 239 | Sliding Window Maximum | Hard |  |  |  |  | 37.1 |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 2 |
| 3648 | Minimum Sensors to Cover Grid | Medium |  |  |  |  | 65.4 |  |  |  |  | 62.5% |  |  |  |  |  | 2 |
| 9 | Palindrome Number | Easy |  |  |  |  | 37.1 |  |  |  |  | 37.5% |  |  |  |  |  | 2 |
| 909 | Snakes and Ladders | Medium |  |  |  |  |  |  |  |  | 37.5% | 37.5% | 6.2% | 8.4% | 8.4% | 21.8% |  | 2 |
| 1290 | Convert Binary Number in a Linked List to Integer | Easy |  |  |  |  |  |  |  |  | 37.5% | 37.5% | 7.0% | 15.7% | 16.6% | 27.9% |  | 2 |
| 46 | Permutations | Medium |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  | 0.4% | 0.9% |  | 2 |
| 605 | Can Place Flowers | Easy |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  | 2.5% | 2.5% |  | 2 |
| 809 | Expressive Words | Medium |  |  |  |  |  |  |  |  |  | 37.5% |  |  |  |  | 11 | 2 |
| 91 | Decode Ways | Medium |  |  |  |  |  |  |  |  |  |  | 3.7% | 3.7% | 3.7% | 13.9% | 9 | 2 |
| 191 | Number of 1 Bits | Easy |  |  |  |  |  |  |  |  |  |  | 1.7% | 1.7% | 1.7% | 14.1% | 4 | 2 |
| 468 | Validate IP Address | Medium |  |  |  |  |  |  |  |  |  |  |  |  | 3.4% | 19.8% | 8 | 2 |
| 981* | Time Based Key-Value Store | Medium |  |  |  |  | 37.1 |  |  |  |  |  |  |  |  |  |  | 1 |
| 127* | Word Ladder | Hard |  |  |  |  | 37.1 |  |  |  |  |  |  |  |  |  |  | 1 |
| 540* | Single Element in a Sorted Array | Medium |  |  |  |  | 37.1 |  |  |  |  |  |  |  |  |  |  | 1 |
| 646* | Maximum Length of Pair Chain | Medium |  |  |  |  | 37.1 |  |  |  |  |  |  |  |  |  |  | 1 |
| 787* | Cheapest Flights Within K Stops | Medium |  |  |  |  | 37.1 |  |  |  |  |  |  |  |  |  |  | 1 |
| 2622* | Cache With Time Limit | Medium |  |  |  |  | 37.1 |  |  |  |  |  |  |  |  |  |  | 1 |
| 743* | Network Delay Time | Medium |  |  |  |  | 37.1 |  |  |  |  |  |  |  |  |  |  | 1 |
| 647 | Palindromic Substrings | Medium |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 1 |
| 2719 | Count of Integers | Hard |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 1 |
| 1606 | Find Servers That Handled Most Number of Requests | Hard |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 1 |
| 136 | Single Number | Easy |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 1 |
| 2986 | Find Third Transaction | Medium |  |  |  |  |  |  |  |  | 75.0% | 75.0% |  |  |  |  |  | 1 |
| 55 | Jump Game | Medium |  |  |  |  |  |  |  |  | 50.0% | 37.5% |  |  |  |  |  | 1 |
| 653 | Two Sum IV - Input is a BST | Easy |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 1 |
| 230 | Kth Smallest Element in a BST | Medium |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 1 |
| 197 | Rising Temperature | Easy |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 1 |
| 560 | Subarray Sum Equals K | Medium |  |  |  |  |  |  |  |  | 37.5% | 37.5% |  |  |  |  |  | 1 |
| 1235 | Maximum Profit in Job Scheduling | Hard |  |  |  |  |  |  |  |  |  |  | 6.7% | 8.9% | 8.9% | 41.0% |  | 1 |
| 246 | Strobogrammatic Number | Easy |  |  |  |  |  |  |  |  |  |  | 3.3% | 3.3% | 7.2% | 18.8% |  | 1 |
| 450 | Delete Node in a BST | Medium |  |  |  |  |  |  |  |  |  |  | 1.9% | 1.9% | 1.9% | 1.9% |  | 1 |
| 739 | Daily Temperatures | Medium |  |  |  |  |  |  |  |  |  |  | 1.0% | 1.0% | 1.0% | 1.0% |  | 1 |
| 905 | Sort Array By Parity | Easy |  |  |  |  |  |  |  |  |  |  | 1.0% | 3.8% | 3.8% | 8.3% |  | 1 |
| 234 | Palindrome Linked List | Easy |  |  |  |  |  |  |  |  |  |  | 0.5% | 1.0% | 1.0% | 1.8% |  | 1 |
| 22 | Generate Parentheses | Medium |  |  |  |  |  |  |  |  |  |  | 0.4% | 1.0% | 1.0% | 1.0% |  | 1 |
| 8 | String to Integer (atoi) | Medium |  |  |  |  |  |  |  |  |  |  | 0.4% | 0.4% | 1.5% | 4.5% |  | 1 |
| 102 | Binary Tree Level Order Traversal | Medium |  |  |  |  |  |  |  |  |  |  | 0.4% | 0.8% | 3.2% | 4.4% |  | 1 |
| 241 | Different Ways to Add Parentheses | Medium |  |  |  |  |  |  |  |  |  |  |  | 3.9% | 3.9% | 3.9% |  | 1 |
| 279 | Perfect Squares | Medium |  |  |  |  |  |  |  |  |  |  |  | 0.9% | 0.9% | 0.9% |  | 1 |
| 14 | Longest Common Prefix | Easy |  |  |  |  |  |  |  |  |  |  |  | 0.7% | 0.7% | 5.2% |  | 1 |
| 108 | Convert Sorted Array to Binary Search Tree | Easy |  |  |  |  |  |  |  |  |  |  |  | 0.6% | 0.6% | 3.4% |  | 1 |
| 344 | Reverse String | Easy |  |  |  |  |  |  |  |  |  |  |  | 0.3% | 1.3% | 21.2% |  | 1 |
| 21 | Merge Two Sorted Lists | Easy |  |  |  |  |  |  |  |  |  |  |  | 0.2% | 1.4% | 3.5% |  | 1 |
| 247 | Strobogrammatic Number II | Medium |  |  |  |  |  |  |  |  |  |  |  |  | 10.4% | 10.4% |  | 1 |
| 628 | Maximum Product of Three Numbers | Easy |  |  |  |  |  |  |  |  |  |  |  |  | 3.7% | 3.7% |  | 1 |
| 143 | Reorder List | Medium |  |  |  |  |  |  |  |  |  |  |  |  | 2.6% | 7.0% |  | 1 |
| 235 | Lowest Common Ancestor of a Binary Search Tree | Easy |  |  |  |  |  |  |  |  |  |  |  |  | 1.8% | 15.5% |  | 1 |
| 189 | Rotate Array | Easy |  |  |  |  |  |  |  |  |  |  |  |  | 1.6% | 3.6% |  | 1 |
| 384 | Shuffle an Array | Medium |  |  |  |  |  |  |  |  |  |  |  |  | 1.5% | 3.4% |  | 1 |
| 144 | Binary Tree Preorder Traversal | Medium |  |  |  |  |  |  |  |  |  |  |  |  | 1.4% | 2.4% |  | 1 |
| 445 | Add Two Numbers II | Medium |  |  |  |  |  |  |  |  |  |  |  |  | 1.2% | 4.8% |  | 1 |
| 173 | Binary Search Tree Iterator | Medium |  |  |  |  |  |  |  |  |  |  |  |  | 0.8% | 0.8% |  | 1 |
| 876 | Middle of the Linked List | Easy |  |  |  |  |  |  |  |  |  |  |  |  | 0.8% | 0.8% |  | 1 |
| 110 | Balanced Binary Tree | Easy |  |  |  |  |  |  |  |  |  |  |  |  | 0.7% | 1.6% |  | 1 |
| 237 | Delete Node in a Linked List | Easy |  |  |  |  |  |  |  |  |  |  |  |  | 0.5% | 6.1% |  | 1 |
| 160 | Intersection of Two Linked Lists | Easy |  |  |  |  |  |  |  |  |  |  |  |  | 0.5% | 5.8% |  | 1 |
| 7 | Reverse Integer | Easy |  |  |  |  |  |  |  |  |  |  |  |  | 0.4% | 1.2% |  | 1 |
| 23 | Merge k Sorted Lists | Hard |  |  |  |  |  |  |  |  |  |  |  |  | 0.4% | 4.9% |  | 1 |
| 19 | Remove Nth Node From End of List | Medium |  |  |  |  |  |  |  |  |  |  |  |  | 0.3% | 1.9% |  | 1 |
| 1854* | Maximum Population Year | Easy* |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 2 | 1 |
| 1010* | Pairs of Songs With Total Durations Divisible by 60 | Medium* |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 2 | 1 |
| 724* | Find Pivot Index | Easy* |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 2 | 1 |
| 526* | Beautiful Arrangement | Medium* |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 3 | 1 |
| 518* | Coin Change 2 | Medium* |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 2 | 1 |
| 347* | Top K Frequent Elements | Medium* |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 3 | 1 |
| 278* | First Bad Version | Easy* |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 2 | 1 |
| 63* | Unique Paths II | Medium* |  |  |  |  |  |  |  |  |  |  |  |  |  |  | 3 | 1 |

Unique problems across all sources: 134

#### liquidslr 1. Thirty Days (Oct 2026) — empty
| LC # | Title | Diff | Freq |
|---|---|---|---|

#### liquidslr 2. Three Months (Oct 2026)
| LC # | Title | Diff | Freq |
|---|---|---|---|
| 146 | [LRU Cache](https://leetcode.com/problems/lru-cache) | Medium | 100.0 |

#### liquidslr 3. Six Months (Oct 2026)
| LC # | Title | Diff | Freq |
|---|---|---|---|
| 146 | [LRU Cache](https://leetcode.com/problems/lru-cache) | Medium | 100.0 |
| 1293 | [Shortest Path in a Grid with Obstacles Elimination](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination) | Hard | 87.8 |
| 525 | [Contiguous Array](https://leetcode.com/problems/contiguous-array) | Medium | 87.8 |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water) | Medium | 87.8 |

#### liquidslr 4. More Than Six Months (Oct 2026)
| LC # | Title | Diff | Freq |
|---|---|---|---|
| 2603 | [Collect Coins in a Tree](https://leetcode.com/problems/collect-coins-in-a-tree) | Hard | 100.0 |
| 5 | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring) | Medium | 91.4 |
| 198 | [House Robber](https://leetcode.com/problems/house-robber) | Medium | 85.6 |
| 212 | [Word Search II](https://leetcode.com/problems/word-search-ii) | Hard | 83.6 |
| 3508 | [Implement Router](https://leetcode.com/problems/implement-router) | Medium | 72.6 |
| 3607 | [Power Grid Maintenance](https://leetcode.com/problems/power-grid-maintenance) | Medium | 72.6 |
| 48 | [Rotate Image](https://leetcode.com/problems/rotate-image) | Medium | 70.7 |
| 1380 | [Lucky Numbers in a Matrix](https://leetcode.com/problems/lucky-numbers-in-a-matrix) | Easy | 70.7 |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters) | Medium | 70.7 |
| 54 | [Spiral Matrix](https://leetcode.com/problems/spiral-matrix) | Medium | 68.5 |
| 412 | [Fizz Buzz](https://leetcode.com/problems/fizz-buzz) | Easy | 63.5 |
| 498 | [Diagonal Traverse](https://leetcode.com/problems/diagonal-traverse) | Medium | 63.5 |
| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray) | Medium | 60.4 |
| 146 | [LRU Cache](https://leetcode.com/problems/lru-cache) | Medium | 60.4 |
| 72 | [Edit Distance](https://leetcode.com/problems/edit-distance) | Medium | 60.4 |
| 1443 | [Minimum Time to Collect All Apples in a Tree](https://leetcode.com/problems/minimum-time-to-collect-all-apples-in-a-tree) | Medium | 60.4 |
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses) | Easy | 56.7 |
| 1 | [Two Sum](https://leetcode.com/problems/two-sum) | Easy | 52.3 |
| 141 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle) | Easy | 52.3 |
| 149 | [Max Points on a Line](https://leetcode.com/problems/max-points-on-a-line) | Hard | 52.3 |
| 202 | [Happy Number](https://leetcode.com/problems/happy-number) | Easy | 52.3 |
| 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers) | Medium | 52.3 |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array) | Easy | 52.3 |
| 394 | [Decode String](https://leetcode.com/problems/decode-string) | Medium | 52.3 |
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals) | Medium | 46.5 |
| 2016 | [Maximum Difference Between Increasing Elements](https://leetcode.com/problems/maximum-difference-between-increasing-elements) | Easy | 46.5 |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock) | Easy | 46.5 |
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands) | Medium | 46.5 |
| 88 | [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array) | Easy | 46.5 |
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list) | Easy | 46.5 |
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome) | Easy | 46.5 |
| 253 | [Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii) | Medium | 46.5 |
| 486 | [Predict the Winner](https://leetcode.com/problems/predict-the-winner) | Medium | 46.5 |
| 25 | [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group) | Hard | 46.5 |
| 79 | [Word Search](https://leetcode.com/problems/word-search) | Medium | 46.5 |
| 15 | [3Sum](https://leetcode.com/problems/3sum) | Medium | 46.5 |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes) | Easy | 38.5 |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams) | Medium | 38.5 |
| 17 | [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number) | Medium | 38.5 |
| 151 | [Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string) | Medium | 38.5 |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence) | Medium | 38.5 |
| 567 | [Permutation in String](https://leetcode.com/problems/permutation-in-string) | Medium | 38.5 |
| 287 | [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number) | Medium | 38.5 |
| 380 | [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1) | Medium | 38.5 |
| 84 | [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram) | Hard | 38.5 |
| 1047 | [Remove All Adjacent Duplicates In String](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string) | Easy | 38.5 |
| 81 | [Search in Rotated Sorted Array II](https://leetcode.com/problems/search-in-rotated-sorted-array-ii) | Medium | 38.5 |
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array) | Medium | 38.5 |
| 75 | [Sort Colors](https://leetcode.com/problems/sort-colors) | Medium | 38.5 |
| 50 | [Pow(x, n)](https://leetcode.com/problems/powx-n) | Medium | 38.5 |
| 273 | [Integer to English Words](https://leetcode.com/problems/integer-to-english-words) | Hard | 38.5 |
| 642 | [Design Search Autocomplete System](https://leetcode.com/problems/design-search-autocomplete-system) | Hard | 38.5 |
| 236 | [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree) | Medium | 38.5 |
| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence) | Medium | 38.5 |
| 76 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring) | Hard | 38.5 |
| 312 | [Burst Balloons](https://leetcode.com/problems/burst-balloons) | Hard | 38.5 |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram) | Easy | 38.5 |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule) | Medium | 38.5 |

#### liquidslr 5. All (Oct 2026)
| LC # | Title | Diff | Freq |
|---|---|---|---|
| 2603 | [Collect Coins in a Tree](https://leetcode.com/problems/collect-coins-in-a-tree) | Hard | 100.0 |
| 5 | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring) | Medium | 91.2 |
| 198 | [House Robber](https://leetcode.com/problems/house-robber) | Medium | 85.2 |
| 212 | [Word Search II](https://leetcode.com/problems/word-search-ii) | Hard | 84.2 |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters) | Medium | 71.9 |
| 3508 | [Implement Router](https://leetcode.com/problems/implement-router) | Medium | 71.9 |
| 3607 | [Power Grid Maintenance](https://leetcode.com/problems/power-grid-maintenance) | Medium | 71.9 |
| 48 | [Rotate Image](https://leetcode.com/problems/rotate-image) | Medium | 70.0 |
| 1380 | [Lucky Numbers in a Matrix](https://leetcode.com/problems/lucky-numbers-in-a-matrix) | Easy | 70.0 |
| 54 | [Spiral Matrix](https://leetcode.com/problems/spiral-matrix) | Medium | 67.8 |
| 146 | [LRU Cache](https://leetcode.com/problems/lru-cache) | Medium | 67.8 |
| 2081 | [Sum of k-Mirror Numbers](https://leetcode.com/problems/sum-of-k-mirror-numbers) | Hard | 67.8 |
| 2448 | [Minimum Cost to Make Array Equal](https://leetcode.com/problems/minimum-cost-to-make-array-equal) | Hard | 67.8 |
| 2047 | [Number of Valid Words in a Sentence](https://leetcode.com/problems/number-of-valid-words-in-a-sentence) | Easy | 65.4 |
| 2067 | [Number of Equal Count Substrings](https://leetcode.com/problems/number-of-equal-count-substrings) | Medium | 65.4 |
| 3047 | [Find the Largest Area of Square Inside Two Rectangles](https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles) | Medium | 65.4 |
| 1784 | [Check if Binary String Has at Most One Segment of Ones](https://leetcode.com/problems/check-if-binary-string-has-at-most-one-segment-of-ones) | Easy | 65.4 |
| 3648 | [Minimum Sensors to Cover Grid](https://leetcode.com/problems/minimum-sensors-to-cover-grid) | Medium | 65.4 |
| 53 | [Maximum Subarray](https://leetcode.com/problems/maximum-subarray) | Medium | 62.6 |
| 412 | [Fizz Buzz](https://leetcode.com/problems/fizz-buzz) | Easy | 62.6 |
| 498 | [Diagonal Traverse](https://leetcode.com/problems/diagonal-traverse) | Medium | 62.6 |
| 72 | [Edit Distance](https://leetcode.com/problems/edit-distance) | Medium | 59.5 |
| 1443 | [Minimum Time to Collect All Apples in a Tree](https://leetcode.com/problems/minimum-time-to-collect-all-apples-in-a-tree) | Medium | 59.5 |
| 1 | [Two Sum](https://leetcode.com/problems/two-sum) | Easy | 55.7 |
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses) | Easy | 55.7 |
| 141 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle) | Easy | 55.7 |
| 2 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers) | Medium | 51.1 |
| 15 | [3Sum](https://leetcode.com/problems/3sum) | Medium | 51.1 |
| 149 | [Max Points on a Line](https://leetcode.com/problems/max-points-on-a-line) | Hard | 51.1 |
| 202 | [Happy Number](https://leetcode.com/problems/happy-number) | Easy | 51.1 |
| 394 | [Decode String](https://leetcode.com/problems/decode-string) | Medium | 51.1 |
| 26 | [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array) | Easy | 51.1 |
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals) | Medium | 45.3 |
| 88 | [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array) | Easy | 45.3 |
| 2016 | [Maximum Difference Between Increasing Elements](https://leetcode.com/problems/maximum-difference-between-increasing-elements) | Easy | 45.3 |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock) | Easy | 45.3 |
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands) | Medium | 45.3 |
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list) | Easy | 45.3 |
| 380 | [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1) | Medium | 45.3 |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams) | Medium | 45.3 |
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome) | Easy | 45.3 |
| 253 | [Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii) | Medium | 45.3 |
| 25 | [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group) | Hard | 45.3 |
| 486 | [Predict the Winner](https://leetcode.com/problems/predict-the-winner) | Medium | 45.3 |
| 236 | [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree) | Medium | 45.3 |
| 79 | [Word Search](https://leetcode.com/problems/word-search) | Medium | 45.3 |
| 283 | [Move Zeroes](https://leetcode.com/problems/move-zeroes) | Easy | 37.1 |
| 151 | [Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string) | Medium | 37.1 |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence) | Medium | 37.1 |
| 17 | [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number) | Medium | 37.1 |
| 567 | [Permutation in String](https://leetcode.com/problems/permutation-in-string) | Medium | 37.1 |
| 239 | [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum) | Hard | 37.1 |
| 81 | [Search in Rotated Sorted Array II](https://leetcode.com/problems/search-in-rotated-sorted-array-ii) | Medium | 37.1 |
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array) | Medium | 37.1 |
| 75 | [Sort Colors](https://leetcode.com/problems/sort-colors) | Medium | 37.1 |
| 50 | [Pow(x, n)](https://leetcode.com/problems/powx-n) | Medium | 37.1 |
| 287 | [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number) | Medium | 37.1 |
| 273 | [Integer to English Words](https://leetcode.com/problems/integer-to-english-words) | Hard | 37.1 |
| 642 | [Design Search Autocomplete System](https://leetcode.com/problems/design-search-autocomplete-system) | Hard | 37.1 |
| 76 | [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring) | Hard | 37.1 |
| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence) | Medium | 37.1 |
| 84 | [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram) | Hard | 37.1 |
| 1047 | [Remove All Adjacent Duplicates In String](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string) | Easy | 37.1 |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule) | Medium | 37.1 |
| 312 | [Burst Balloons](https://leetcode.com/problems/burst-balloons) | Hard | 37.1 |
| 1293 | [Shortest Path in a Grid with Obstacles Elimination](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination) | Hard | 37.1 |
| 9 | [Palindrome Number](https://leetcode.com/problems/palindrome-number) | Easy | 37.1 |
| 525 | [Contiguous Array](https://leetcode.com/problems/contiguous-array) | Medium | 37.1 |
| 981* | [Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store) | Medium | 37.1 |
| 127* | [Word Ladder](https://leetcode.com/problems/word-ladder) | Hard | 37.1 |
| 540* | [Single Element in a Sorted Array](https://leetcode.com/problems/single-element-in-a-sorted-array) | Medium | 37.1 |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram) | Easy | 37.1 |
| 646* | [Maximum Length of Pair Chain](https://leetcode.com/problems/maximum-length-of-pair-chain) | Medium | 37.1 |
| 787* | [Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops) | Medium | 37.1 |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water) | Medium | 37.1 |
| 2622* | [Cache With Time Limit](https://leetcode.com/problems/cache-with-time-limit) | Medium | 37.1 |
| 743* | [Network Delay Time](https://leetcode.com/problems/network-delay-time) | Medium | 37.1 |
