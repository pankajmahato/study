# LRU Cache leads Cisco's thin 2026 signal

The most recent hard data on Cisco LeetCode questions is the liquidslr company-tag scrape committed **21 Oct 2026**. In it, the 30-day bucket is **empty**, the 3-month bucket holds **only LC 146 LRU Cache**, and the 6-month bucket adds **LC 1293 Shortest Path in a Grid with Obstacles Elimination, LC 525 Contiguous Array and LC 11 Container With Most Water**. An Aug 2026 snapshot (and the matching snehasishroy "as of 12 July" 2026 data) also lists **LC 15 3Sum and LC 1 Two Sum**. The mid-2025 snapshot had a different and larger "recent" set, led by **LC 3508 Implement Router, LC 1380 Lucky Numbers in a Matrix, LC 198 House Robber and LC 5 Longest Palindromic Substring**. Across four scraped repos spanning 2020–2026 there are **134 unique Cisco-tagged problems**. Ten appear in all four, from House Robber and Word Search II to Merge Intervals and Maximum Subarray. First-hand reports agree with that classic core: **Maximum Subarray (53), LRU Cache (146), House Robber (198), Merge Intervals (56) and linked-list reversal (206/92)** each appear in more than one independent account. Cisco's online assessment is a different test from its live rounds. Campus OAs pair about 40 networking/OS MCQs with 1–2 Medium-to-Hard DP or graph problems, and experienced-hire OAs give 3–5 coding problems in 90 minutes. Live rounds usually ask one or two well-known Easy/Medium problems and spend the rest of the time on networking, OS and design. The data has real limits. The recent buckets come from one or two scrapes of a handful of reports, the frequency scores are relative, Glassdoor, Blind and LeetCode Discuss were read mostly through search snippets, and many LeetCode mappings below are inferences, marked as such.

## The 2026 buckets hold six problems, and mid-2025 held eighteen

The freshest source is liquidslr/leetcode-company-wise-problems. Its Cisco folder was last updated 21 Oct 2026 ("Update Problem [Oct 20]"). The buckets are presumably relative to the scrape date, so "six months" covers roughly late April to October 2026 ([commit history](https://api.github.com/repos/liquidslr/leetcode-company-wise-problems/commits?path=Cisco)). The frequency column is a **relative score where the top item is 100**, so with one to four items per bucket a 100 says almost nothing about absolute volume. The second recent source, snehasishroy, committed 15 Aug 2026 with data labelled "as of 12 July". Its 30-day, 3-month and 6-month files match liquidslr's 16 Aug 2026 snapshot almost exactly (only Two Sum differs), so **the two are not independent confirmations** ([snehasishroy commits](https://api.github.com/repos/snehasishroy/leetcode-companywise-interview-questions/commits?path=cisco)).

| Bucket (source, snapshot) | LC # | Title | Difficulty | Freq |
|---|---|---|---|---|
| **30 days** (liquidslr, Oct 2026) | — | *empty* | — | — |
| **3 months** (liquidslr, Oct 2026) | 146 | LRU Cache | Medium | 100.0 |
| **6 months** (liquidslr, Oct 2026) | 146 | LRU Cache | Medium | 100.0 |
| | 1293 | Shortest Path in a Grid with Obstacles Elimination | Hard | 87.8 |
| | 525 | Contiguous Array | Medium | 87.8 |
| | 11 | Container With Most Water | Medium | 87.8 |
| **30 days** (snehasishroy, ~Jul 2026) | 1293 | Shortest Path in a Grid with Obstacles Elimination | Hard | 100% |
| **3 months** (snehasishroy ~Jul 2026; same in liquidslr 16 Aug 2026) | 1293 | Shortest Path in a Grid with Obstacles Elimination | Hard | 100% |
| | 525 | Contiguous Array | Medium | 100% |
| **6 months** (snehasishroy ~Jul 2026; liquidslr 16 Aug 2026 adds Two Sum) | 15 | 3Sum | Medium | 100% |
| | 1293 | Shortest Path in a Grid with Obstacles Elimination | Hard | 100% |
| | 525 | Contiguous Array | Medium | 100% |
| | 1 | Two Sum *(liquidslr Aug only)* | Easy | 100 |

Sources: [liquidslr 3-month CSV](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/2.%20Three%20Months.csv), [liquidslr 6-month CSV](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/3.%20Six%20Months.csv), [liquidslr 6-month @ 16 Aug 2026](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/03850eb5d16892514491cf1381c32ec0330a2719/Cisco/3.%20Six%20Months.csv), [snehasishroy 30-day](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/thirty-days.csv), [snehasishroy 6-month](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/six-months.csv).

The 20 Jun 2025 liquidslr snapshot is the best "a year ago" comparison. It shows a much broader recent set, which suggests more people tagged Cisco problems in early 2025 than in 2026 ([30d](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/a0c0e0fbe798c03e5bb4c46fe9a8573ae4645c39/Cisco/1.%20Thirty%20Days.csv), [3mo](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/a0c0e0fbe798c03e5bb4c46fe9a8573ae4645c39/Cisco/2.%20Three%20Months.csv), [6mo](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/a0c0e0fbe798c03e5bb4c46fe9a8573ae4645c39/Cisco/3.%20Six%20Months.csv)).

| Bucket (liquidslr, 20 Jun 2025) | LC # | Title | Difficulty | Freq |
|---|---|---|---|---|
| **30 days** | 1380 | Lucky Numbers in a Matrix | Easy | 100.0 |
| **3 months** | 3508 | Implement Router | Medium | 100.0 |
| | 198 | House Robber | Medium | 79.5 |
| | 5 | Longest Palindromic Substring | Medium | 73.1 |
| | 1380 | Lucky Numbers in a Matrix | Easy | 73.1 |
| | 48 | Rotate Image | Medium | 64.1 |
| | 412 | Fizz Buzz | Easy | 64.1 |
| | 3 | Longest Substring Without Repeating Characters | Medium | 64.1 |
| | 141 | Linked List Cycle | Easy | 64.1 |
| **6 months** | 5 | Longest Palindromic Substring | Medium | 100.0 |
| | 198 | House Robber | Medium | 96.5 |
| | 3508 | Implement Router | Medium | 92.4 |
| | 1380 | Lucky Numbers in a Matrix | Easy | 87.4 |
| | 54 | Spiral Matrix | Medium | 80.9 |
| | 412 | Fizz Buzz | Easy | 76.8 |
| | 3 | Longest Substring Without Repeating Characters | Medium | 71.8 |
| | 48 | Rotate Image | Medium | 71.8 |
| | 146 | LRU Cache | Medium | 65.3 |
| | 149 | Max Points on a Line | Hard | 65.3 |
| | 26 | Remove Duplicates from Sorted Array | Easy | 56.2 |
| | 88 | Merge Sorted Array | Easy | 56.2 |
| | 253 | Meeting Rooms II | Medium | 56.2 |
| | 17 | Letter Combinations of a Phone Number | Medium | 56.2 |
| | 567 | Permutation in String | Medium | 56.2 |
| | 2016 | Maximum Difference Between Increasing Elements | Easy | 56.2 |
| | 56 | Merge Intervals | Medium | 56.2 |
| | 141 | Linked List Cycle | Easy | 56.2 |

The recent set has turned over completely between snapshots. Mid-2025 was dominated by matrix and string Easy/Mediums plus the networking-flavoured Implement Router. Mid-2026 moved to grid BFS with state (1293), prefix-sum hashing (525) and 3Sum/Two Sum. October 2026 is LRU Cache and Container With Most Water. Only **LRU Cache** appears in both the 2025 and the late-2026 recent windows. For anyone interviewing now, that makes it the single best-supported "currently asked" problem. Several high-frequency older entries are recent LeetCode contest problems: Collect Coins in a Tree (2603), Implement Router (3508), Power Grid Maintenance (3607) and Minimum Sensors to Cover Grid (3648). Their presence most plausibly reflects candidates tagging OA problems that resemble those contest questions, which makes them good OA practice but weak predictors of live rounds ([liquidslr All.csv](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/5.%20All.csv)).

## First-hand reports, newest to oldest, name few problems after 2025

Search found **no 2026 first-hand report that names a specific LeetCode problem**. The two 2026 accounts are a Bengaluru Cyber Security Engineer fresher interview on 10 Sep 2026 with only networking questions ([GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-cyber-security-engineer-interview-experience-2026/)), and an FY'26 Winter Intern + FTE post whose technical round ended in a chat/help-system design question ([LeetCode 7526450](https://leetcode.com/discuss/post/7526450/cisco-fy26-winter-intern-fte-detailed-in-n0hu/)). Most 2023–2025 reports come from India campus or Code with Cisco pipelines. The table marks every LeetCode mapping as **stated** (the source named or linked it), **strong** (the description matches one LeetCode problem), **inferred** (approximate), or **vague** (no confident mapping). Dates marked "~" are estimated from the LeetCode post-ID sequence.

| Date | Role / level / location | Round | Problem as reported → LeetCode mapping | Source |
|---|---|---|---|---|
| 10 Sep 2026 | Cyber Security Engineer, fresher, Bengaluru | Tech | No coding (OSI, TCP/UDP, subnetting, DNS, VPN) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-cyber-security-engineer-interview-experience-2026/) |
| ~Jan 2026 post | FY'26 Winter Intern + FTE, India (off-campus) | Tech R1 | Chat/help-system design; no LC problem | [LC 7526450](https://leetcode.com/discuss/post/7526450/cisco-fy26-winter-intern-fte-detailed-in-n0hu/) |
| 17 Dec 2025 post (OA 24 Jun, interviews 6 Aug 2025) | Code With Cisco'25 Intern + FTE, India | Interview day | "Printer Process Scheduling" → maybe LC 2073 Time Needed to Buy Tickets (Easy) (**speculative**); "Monte Carlo puzzle", "Recursion + DFS puzzle" (**vague**) | [LC 7419117](https://leetcode.com/discuss/post/7419117/code-with-cisco25-codeathon-interview-in-vzuy/) |
| 21 Oct 2025 | Analyst, campus | DSA | Smallest subarray with sum > X → **LC 209 Minimum Size Subarray Sum** (Medium, inferred); Minimum Platforms → **LC 253 Meeting Rooms II** (Medium, inferred); a hard DP at the end (vague) | [LC 7289660](https://leetcode.com/discuss/interview-experience/7289660/) |
| ~Sep 2025 (GfG updated 25 Sep) | SWE Intern 2025, India | OA + Tech R1 | OA: Trie problem → LC 208 (Medium, inferred); R1: **LC 146 LRU Cache** (Medium, strong) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-internship-2025/) |
| Aug 2025 | Not stated, Bengaluru | OA | "Very hard", one LeetCode Hard (vague) | [Glassdoor](https://www.glassdoor.ca/Interview/Cisco-Interview-E1425-RVW99961944.htm) |
| 1 Aug 2025 | SWE New Grad, United States, no offer | OA | Count occurrences of the max element (no LC; like HackerRank Birthday Cake Candles); print a chessboard pattern | [Taro](https://www.jointaro.com/interviews/companies/cisco/experiences/software-engineer-new-grad-united-states-august-1-2025-no-offer-neutral-37eff543/) |
| 26 Jul 2025 | Experienced, 4.5 YOE, location not stated (ghosted) | 2 tech rounds after 5-question OA | Next Greater Element → **LC 496/503** (inferred); **LC 49 Group Anagrams** (stated); **LC 92 Reverse Linked List II** (stated) | [LC 7007627](https://leetcode.com/discuss/interview-experience/7007627) |
| ~mid-2025 | Graduate Software Engineer | 2 tech rounds | "Implement an LRU cache" → **LC 146** (strong); "2 medium leetcode-like questions" | [Glassdoor](https://www.glassdoor.com/Interview/Cisco-Graduate-Software-Engineer-Interview-Questions-EI_IE1425.0,5_KO6,32.htm) |
| 2025 | Not stated | OA | OA in Cisco's own recorded IDE, included DP (vague) | [Glassdoor](https://www.glassdoor.co.uk/Interview/Cisco-Interview-E1425-RVW96750334.htm) |
| 19–20 Feb 2025 | CWIP 2nd-year summer intern, India campus | OA, R1, R2 | OA: linked-list + sorting (vague); R1: subset-sum count → LC 416/494 (inferred); R2: **LC 141 Linked List Cycle** (strong), Sudoku approach → LC 37 (inferred) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-women-internship-program-cwip-on-campus-2025-2nd-year-summer-internship/) |
| 24 Jan 2025 | SDE (Go), 3 YOE, location not stated, rejected | R1, R2 | **LC 53 Maximum Subarray** (stated, linked); Fibonacci with goroutines/channels (no LC) | [LC 6323099](https://leetcode.com/discuss/interview-experience/6323099/) |
| 14 Dec 2024 posts (interviews Sep–Oct 2024) | SWE Intern (Summer 2026), India campus | OA + R1 | OA: one DP + one graph BFS, Medium-Hard (vague); R1: linked-list reverse/delete → **LC 206**, LC 237/203 (inferred) | [LC 6146798](https://leetcode.com/discuss/interview-experience/6146798/), [LC 6146267](https://leetcode.com/discuss/post/6146267/) |
| Nov 2024 | Software Engineer 2 | OA | String-order check (vague); **LC 198 House Robber** (stated, linked); **LC 54 Spiral Matrix** (stated, linked) | [LC 6066363](https://leetcode.com/discuss/interview-experience/6066363/) |
| 14–28 Oct 2024 (OA 2 Sep 2024) | Summer Intern 2025, off-campus referral, India, selected | OA + R1 | OA: DP + Graph (vague); R1: frequency of characters in alphabetical order → LC 451 (weak inference) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-summer-internship-interview-experience-off-campus-2025-summer-1/) |
| ~Oct 2024 | SDE-2, 2 YOE | OA | Easy sliding window (vague); max-coins variant of **LC 322 Coin Change** (variant, not on LC) | [LC 5908835](https://leetcode.com/discuss/interview-question/5908835/Cisco-or-SDE-2-or-OA-or-2-yr-exp/) |
| 27 Sep 2024 | SWE Intern (Network/Embedded/App), India, not selected | Tech | "Number of denominations" → LC 322/518 (inferred) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-india-interview-experience-software-engineer-intern24/) |
| ~Jul–Aug 2024 | Role not stated | OA (HackerRank, 90 min) | Apple grouping by max weight diff → **LC 2294** (inferred); water jug → **LC 365** (inferred). A second snippet describes this thread as 2 Easy / 2 Medium / 1 Hard | [LC 5546515](https://leetcode.com/discuss/interview-question/5546515/Cisco-OA/) |
| 1 Jul 2024 | SWE Intern, Bengaluru, no offer | Tech | "LeetCode medium binary search over solution space" → LC 875-type (inferred) | [Taro](https://www.jointaro.com/interviews/companies/cisco/experiences/software-engineer-intern-bengaluru-july-1-2024-no-offer-negative-7b4f6f8a/) |
| ~Jun 2024 | Cisco Meraki SWE Intern, London | Tech | Router-themed overlapping intervals → **LC 56** (inferred) | [LC 5267869](https://leetcode.com/discuss/interview-experience/5267869/Interview-Experience-at-Cisco-Meraki(SWE-Intern)-(Cisco)/) |
| ~May–Sep 2024 | SWE Intern via Code with Cisco, India, selected | Tech | Implement BST or DLL → LC 701/707 (inferred); optimized bubble sort | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-internship-2024/) |
| 2024 | SWE on-campus, CSE, not selected | Tech | Compare two strings with bitwise ops only (no LC) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-on-campus-2024/) |
| 16 Dec 2023 | Intern, India | OA + rounds | Bit manipulation (vague); Floyd–Warshall → LC 1334 (inferred); Netflix system design | [LC 4411641](https://leetcode.com/discuss/interview-experience/4411641/) |
| ~Nov 2023 | SWE Intern + FTE, Bangalore, offer | Tech | DP similar to **LC 741 Cherry Pickup** (Hard, "similar"); dictionary design → LC 208 Trie (inferred) | [LC 4264700](https://leetcode.com/discuss/post/4264700/Cisco-or-SWE-(Intern-+-FTE)-or-Banglore-Offer/) |
| 13 Nov 2023 | Technical Consulting Engineer, Bengaluru, offer | Tech | Networking only, no coding | [LC 4282163](https://leetcode.com/discuss/interview-experience/4282163/) |
| 27 Sep 2023 | SDE Summer Intern 2024 (Webex), India | Ideathon OA + R1 | OA: similar to **LC 55 Jump Game** (stated); R1: **LC 1 Two Sum** (stated); web crawler → LC 1236 (loose) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-sde-summer-intern-2024/) |
| 27 Sep 2023 | SWE Summer Intern 2023, off-campus, not selected | Tech | Single element among pairs → **LC 136** (strong); 2nd-largest in BST → LC 230 (inferred) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-summer-internship-off-campus-2023/) |
| Jun–Sep 2023 | Code with Cisco G4, Intern + FTE, Bengaluru, selected | Team OA + R3 | OA: CF 1132F → **LC 664 Strange Printer** (Hard, inferred); CSES 1097 → **LC 486 Predict the Winner** (inferred); R3: **LC 160 Intersection of Two Linked Lists** (strong) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-g4-code-with-cisco-2023/) |
| ~Aug 2023 | SDE Cloud Apps, Intern + FTE, Bengaluru | OA + R1 | OA: medium BFS graph (vague); R1: queue + hashmap string problem → maybe LC 387 (speculative) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-for-cloud-applications-6-month-internship-fte-on-campus/) |
| Nov 2022 | SWE New Grad, Bengaluru, offer | OA / tech | DP similar to **LC 312 Burst Balloons** ("similar"); easy implementation; medium bit manipulation (vague) | [LC 2920350](https://leetcode.com/discuss/interview-experience/2920350/Cisco-or-Software-Engineer-New-Grad-or-Bengaluru-or-Nov-2022-OFFER/) |
| ~Aug 2022 | SWE, USA | OA | HackerRank, 90 min, three unnamed LC Mediums | [LC 2441554](https://leetcode.com/discuss/interview-experience/2441554/) |
| ~Apr 2022 | SDE-1 | OA (SHL) | **LC 394 Decode String**, **LC 53 Maximum Subarray**; digit-sum count → LC 1399/2180 (inferred) | [LC 1908439](https://leetcode.com/discuss/interview-question/1908439/cisco-oa-sde-1) |
| ~Mar 2022 | SDE2, offer | Tech | **LC 15 3Sum** (stated); random-pointer list → LC 138 (inferred) | [LC 1829106](https://leetcode.com/discuss/interview-question/1829106/cisco-sde2-2022-offer) |
| Jan 2022 | SWE II (G6), Bangalore, offer | Tech | Sort 0/1/2 → **LC 75** (strong); **LC 3** (stated); LC 380 variant; **LC 229 Majority Element II**; API rate limiter LLD | [LC 1689868](https://leetcode.com/discuss/interview-experience/1689868/cisco-software-engineer-ii-g6-bangalore-jan-2022-offer/) |
| Oct–Dec 2021 | SWE, Bangalore, accepted | OA + tech | OA: two unnamed mediums; tech: frequency-map easy (vague); vending-machine design | [LC 1645339](https://leetcode.com/discuss/post/1645339/cisco-software-engineer-bangalore-december-2021-accept/) |
| ~Aug 2021 | New grad, on-campus, India | OA | **LC 809 Expressive Words** (stated in title) | [LC 1384489](https://leetcode.com/discuss/interview-question/1384489/cisco-online-assessment-on-campus-2022-grad-expressive-words), [LC 1381430](https://leetcode.com/discuss/interview-experience/1381430/) |
| 2021 | SWE (Network/Embedded/App), on-campus, selected | OA + R3 | OA: Snake and Ladder → **LC 909** (inferred); R3: Fibonacci → LC 509; linked-list insert → LC 707 (inferred) | [GfG](https://www.geeksforgeeks.org/?p=495390) |
| Nov 2020 | SWE 3, Bangalore, offer | R1–R3 | **LC 1197 Minimum Knight Moves** (stated); **LC 103 Zigzag Level Order** (stated) | [LC 938848](https://leetcode.com/discuss/interview-experience/938848/cisco-software-engineer-3-bangalore-nov-2020-offer) |
| ~Aug 2020 ("OA 2021") | OA candidate | OA | **LC 53**, **LC 198** (linked) | [LC 800878](https://leetcode.com/discuss/interview-question/800878/cisco-oa-2021) |
| 2019–20 | SDE-1, India | Tech R2 | Optimal Strategy for a Game → LC 486/877 (inferred); aggressive cows → LC 1552 (inferred) | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-1/) |
| Jun 2019 | Cisco Meraki Full-Stack SE, San Francisco, rejected | Phone screen 2 | **LC 56 Merge Intervals** (stated) | [LC 347384](https://leetcode.com/discuss/post/347384/cisco-meraki-full-stack-se-sfo-june-2019-reject/) |
| ~2019 | Senior SWE Backend, US (inferred) | Tech | **LC 4, LC 1, LC 14, LC 23** (stated) | [LC 297403](https://leetcode.com/discuss/post/297403/cisco-senior-software-engineer-backend/) |
| ~Sep 2018 | Cisco Meraki SWE Intern, San Francisco | Phone (CoderPad) | **LC 56 Merge Intervals** (stated) | [LC 217646](https://leetcode.com/discuss/post/217646/cisco-meraki-phone-interview-swe-internship/) |
| Undated | SWE II, 2–5 YOE (experienced) | OA + Tech II | OA: 5 problems / 90 min; sort binary string → LC 75/905 (inferred); triplet sum → **LC 15** (inferred) | [GfG](https://www.geeksforgeeks.org/?p=566128) |
| Undated | SWE (IT/Supply Chain), Bangalore, selected | OA + Tech | OA: **LC 3** (strong), maximize parenthesized expression → LC 241 (related); Tech: **LC 876** (strong), two missing numbers → LC 268 extension | [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineer-2/) |
| Undated | OA candidate | OA | **LC 212 Word Search II** ("LC hard on OA") | [Blind](https://www.teamblind.com/post/cisco-asking-lc-hard-on-oa-8lqd4jvp) |

Some aggregator guides add further candidates: two queens attacking on a chessboard, longest-prefix match over a stream of IPs, Count and Say (LC 38) and LFU Cache (LC 460). None of them is a first-hand report, so treat them as unverified ([interviewfox](https://interviewfox.ai/interview-questions/cisco-hackerrank/), [Dataford](https://dataford.io/interview-guides/cisco/software-engineer)).

## The full consolidated list spans 134 scraped problems plus ~30 report-only ones

The consolidated table below merges every row from liquidslr (Oct 2026), snehasishroy (Jul/Aug 2026), hxu296 (May 2022) and krishnadey30 (Aug 2020). In the **Newest signal** column, L = liquidslr, S = snehasishroy, H = hxu296 and K = krishnadey30. "L 3mo Oct-26" means the liquidslr 3-month bucket in the October 2026 scrape. "L 6mo Jun-25" means the 2025 snapshot. ">6mo 2026" means it is listed only in the 2026 "more than six months" bucket, and "All only" means it is present only in an all-time file. **Repos** counts how many of the four repos list the problem. A `*` on the LC number means no source carried an ID and the number comes from title matching against the LeetCode catalogue. A **FH** marker means at least one first-hand report above maps to it, with "(inf)" when that mapping is inferred. Source files: [L All](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/5.%20All.csv), [L >6mo](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/4.%20More%20Than%20Six%20Months.csv), [S all](https://raw.githubusercontent.com/snehasishroy/leetcode-companywise-interview-questions/master/cisco/all.csv), [K alltime](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_alltime.csv), [K 6mo](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_6months.csv), [H](https://raw.githubusercontent.com/hxu296/leetcode-company-wise-problems-2022/main/companies/Cisco.csv).

### Recent-bucket problems (2025–2026 windows), most recent first

| LC # | Title | Diff | Newest signal | Repos | First-hand |
|---|---|---|---|---|---|
| 146 | LRU Cache | Medium | L 3mo Oct-26 (also L 6mo Jun-25) | 3 | FH 2025 ×2 |
| 1293 | Shortest Path in a Grid with Obstacles Elimination | Hard | L 6mo Oct-26; S 30d Jul-26 | 2 | — |
| 525 | Contiguous Array | Medium | L 6mo Oct-26; S 3mo Jul-26 | 2 | — |
| 11 | Container With Most Water | Medium | L 6mo Oct-26 | 2 | — |
| 15 | 3Sum | Medium | S 6mo Jul-26; L 6mo Aug-26 | 4 | FH 2022; undated (inf) |
| 1 | Two Sum | Easy | L 6mo Aug-26 | 3 | FH 2023, ~2019 |
| 1380 | Lucky Numbers in a Matrix | Easy | L 30d Jun-25 | 2 | — |
| 3508 | Implement Router | Medium | L 3mo Jun-25 (#1) | 2 | — |
| 198 | House Robber | Medium | L 3mo Jun-25 | 4 | FH Nov 2024 OA, 2020 OA |
| 5 | Longest Palindromic Substring | Medium | L 3mo Jun-25 | 3 | — |
| 48 | Rotate Image | Medium | L 3mo Jun-25 | 4 | — |
| 412 | Fizz Buzz | Easy | L 3mo Jun-25 | 3 | — |
| 3 | Longest Substring Without Repeating Characters | Medium | L 3mo Jun-25 | 3 | FH 2022; undated OA |
| 141 | Linked List Cycle | Easy | L 3mo Jun-25 | 3 | FH Feb 2025 |
| 54 | Spiral Matrix | Medium | L 6mo Jun-25 | 3 | FH Nov 2024 OA |
| 149 | Max Points on a Line | Hard | L 6mo Jun-25 | 2 | — |
| 26 | Remove Duplicates from Sorted Array | Easy | L 6mo Jun-25 | 3 | — |
| 88 | Merge Sorted Array | Easy | L 6mo Jun-25 | 3 | — |
| 253 | Meeting Rooms II | Medium | L 6mo Jun-25 | 3 | FH Oct 2025 (inf) |
| 17 | Letter Combinations of a Phone Number | Medium | L 6mo Jun-25 | 3 | — |
| 567 | Permutation in String | Medium | L 6mo Jun-25 | 2 | — |
| 2016 | Maximum Difference Between Increasing Elements | Easy | L 6mo Jun-25 | 3 | — |
| 56 | Merge Intervals | Medium | L 6mo Jun-25 | 4 | FH 2018, 2019, 2024 (inf) |

### Older 2026-scrape problems (">6 months" or all-time only in L/S)

| LC # | Title | Diff | Newest signal | Repos | First-hand |
|---|---|---|---|---|---|
| 2603 | Collect Coins in a Tree | Hard | >6mo 2026 (top, 100) | 2 | — |
| 212 | Word Search II | Hard | >6mo 2026 | 4 | FH Blind OA (undated) |
| 3607 | Power Grid Maintenance | Medium | >6mo 2026 | 2 | — |
| 498 | Diagonal Traverse | Medium | >6mo 2026 | 2 | — |
| 53 | Maximum Subarray | Medium | >6mo 2026 | 4 | FH Jan 2025, 2022 OA, 2020 OA |
| 72 | Edit Distance | Medium | >6mo 2026 | 2 | — |
| 1443 | Minimum Time to Collect All Apples in a Tree | Medium | >6mo 2026 | 2 | — |
| 20 | Valid Parentheses | Easy | >6mo 2026 | 4 | — |
| 202 | Happy Number | Easy | >6mo 2026 | 2 | — |
| 2 | Add Two Numbers | Medium | >6mo 2026 | 3 | — |
| 394 | Decode String | Medium | >6mo 2026 | 4 | FH 2022 OA |
| 121 | Best Time to Buy and Sell Stock | Easy | >6mo 2026 | 4 | — |
| 200 | Number of Islands | Medium | >6mo 2026 | 3 | — |
| 206 | Reverse Linked List | Easy | >6mo 2026 | 3 | FH 2024 (inf) |
| 125 | Valid Palindrome | Easy | >6mo 2026 | 3 | — |
| 486 | Predict the Winner | Medium | >6mo 2026 | 2 | FH 2023 OA, 2019-20 (inf) |
| 25 | Reverse Nodes in k-Group | Hard | >6mo 2026 | 3 | — |
| 79 | Word Search | Medium | >6mo 2026 | 2 | — |
| 49 | Group Anagrams | Medium | >6mo 2026 | 4 | FH Jul 2025 |
| 283 | Move Zeroes | Easy | >6mo 2026 | 2 | — |
| 151 | Reverse Words in a String | Medium | >6mo 2026 | 3 | — |
| 128 | Longest Consecutive Sequence | Medium | >6mo 2026 | 2 | — |
| 287 | Find the Duplicate Number | Medium | >6mo 2026 | 2 | — |
| 380 | Insert Delete GetRandom O(1) | Medium | >6mo 2026 | 2 | FH 2022 (variant) |
| 84 | Largest Rectangle in Histogram | Hard | >6mo 2026 | 2 | — |
| 1047 | Remove All Adjacent Duplicates In String | Easy | >6mo 2026 | 2 | — |
| 81 | Search in Rotated Sorted Array II | Medium | >6mo 2026 | 2 | — |
| 33 | Search in Rotated Sorted Array | Medium | >6mo 2026 | 3 | — |
| 75 | Sort Colors | Medium | >6mo 2026 | 2 | FH 2022 (strong), undated (inf) |
| 50 | Pow(x, n) | Medium | >6mo 2026 | 2 | — |
| 273 | Integer to English Words | Hard | >6mo 2026 | 2 | — |
| 642 | Design Search Autocomplete System | Hard | >6mo 2026 | 2 | — |
| 236 | Lowest Common Ancestor of a Binary Tree | Medium | >6mo 2026 | 2 | — |
| 1143 | Longest Common Subsequence | Medium | >6mo 2026 | 2 | — |
| 76 | Minimum Window Substring | Hard | >6mo 2026 | 2 | — |
| 312 | Burst Balloons | Hard | >6mo 2026 | 2 | FH 2022 ("similar") |
| 242 | Valid Anagram | Easy | >6mo 2026 | 2 | — |
| 207 | Course Schedule | Medium | >6mo 2026 | 3 | — |
| 2081 | Sum of k-Mirror Numbers | Hard | S >6mo 2026; L All | 2 | — |
| 2448 | Minimum Cost to Make Array Equal | Hard | S >6mo 2026; L All | 2 | — |
| 2047 | Number of Valid Words in a Sentence | Easy | S >6mo 2026; L All | 2 | — |
| 2067 | Number of Equal Count Substrings | Medium | S >6mo 2026; L All | 2 | — |
| 3047 | Find the Largest Area of Square Inside Two Rectangles | Medium | S >6mo 2026; L All | 2 | — |
| 1784 | Check if Binary String Has at Most One Segment of Ones | Easy | S >6mo 2026; L All | 3 | — |
| 239 | Sliding Window Maximum | Hard | S >6mo 2026; L All | 2 | — |
| 909 | Snakes and Ladders | Medium | S >6mo 2026 | 2 | FH 2021 OA (inf) |
| 1290 | Convert Binary Number in a Linked List to Integer | Easy | S >6mo 2026 | 2 | — |
| 46 | Permutations | Medium | S >6mo 2026 | 2 | — |
| 605 | Can Place Flowers | Easy | S >6mo 2026 | 2 | — |
| 647 | Palindromic Substrings | Medium | S >6mo 2026 | 1 | — |
| 2719 | Count of Integers | Hard | S >6mo 2026 | 1 | — |
| 1606 | Find Servers That Handled Most Number of Requests | Hard | S >6mo 2026 | 1 | — |
| 136 | Single Number | Easy | S >6mo 2026 | 1 | FH 2023 (strong) |
| 2986 | Find Third Transaction (SQL) | Medium | S >6mo 2026 | 1 | — |
| 55 | Jump Game | Medium | S >6mo 2026 | 1 | FH 2023 OA ("similar") |
| 653 | Two Sum IV - Input is a BST | Easy | S >6mo 2026 | 1 | — |
| 230 | Kth Smallest Element in a BST | Medium | S >6mo 2026 | 1 | FH 2023 (inf) |
| 197 | Rising Temperature (SQL) | Easy | S >6mo 2026 | 1 | — |
| 560 | Subarray Sum Equals K | Medium | S >6mo 2026 | 1 | — |
| 3648 | Minimum Sensors to Cover Grid | Medium | All only 2026 | 2 | — |
| 9 | Palindrome Number | Easy | All only 2026 | 2 | — |
| 809 | Expressive Words | Medium | S All 2026; H 2022 | 2 | FH 2021 OA |
| 981* | Time Based Key-Value Store | Medium | L All only 2026 | 1 | — |
| 127* | Word Ladder | Hard | L All only 2026 | 1 | — |
| 540* | Single Element in a Sorted Array | Medium | L All only 2026 | 1 | — |
| 646* | Maximum Length of Pair Chain | Medium | L All only 2026 | 1 | — |
| 787* | Cheapest Flights Within K Stops | Medium | L All only 2026 | 1 | — |
| 2622* | Cache With Time Limit | Medium | L All only 2026 | 1 | — |
| 743* | Network Delay Time | Medium | L All only 2026 | 1 | — |

### Legacy-only problems (2020 krishnadey30 and 2022 hxu296), weak current signal

| LC # | Title | Diff | Newest signal | Repos | First-hand |
|---|---|---|---|---|---|
| 91 | Decode Ways | Medium | H 2022 (9 occ.); K 6mo 2020 | 2 | — |
| 191 | Number of 1 Bits | Easy | H 2022; K 6mo 2020 | 2 | — |
| 468 | Validate IP Address | Medium | H 2022 (8 occ.); K 2y | 2 | OA snippet (inf, attribution uncertain) |
| 1854* | Maximum Population Year | Easy | H 2022 | 1 | — |
| 1010* | Pairs of Songs With Total Durations Divisible by 60 | Medium | H 2022 | 1 | — |
| 724* | Find Pivot Index | Easy | H 2022 | 1 | — |
| 526* | Beautiful Arrangement | Medium | H 2022 | 1 | — |
| 518* | Coin Change II | Medium | H 2022 | 1 | FH 2024 (inf) |
| 347* | Top K Frequent Elements | Medium | H 2022 | 1 | — |
| 278* | First Bad Version | Easy | H 2022 | 1 | — |
| 63* | Unique Paths II | Medium | H 2022 | 1 | — |
| 1235 | Maximum Profit in Job Scheduling | Hard | K 6mo 2020 | 1 | — |
| 246 | Strobogrammatic Number | Easy | K 6mo 2020 | 1 | — |
| 450 | Delete Node in a BST | Medium | K 6mo 2020 | 1 | — |
| 739 | Daily Temperatures | Medium | K 6mo 2020 | 1 | — |
| 905 | Sort Array By Parity | Easy | K 6mo 2020 | 1 | FH undated (inf) |
| 234 | Palindrome Linked List | Easy | K 6mo 2020 | 1 | — |
| 22 | Generate Parentheses | Medium | K 6mo 2020 | 1 | — |
| 8 | String to Integer (atoi) | Medium | K 6mo 2020 | 1 | — |
| 102 | Binary Tree Level Order Traversal | Medium | K 6mo 2020 | 1 | — |
| 241 | Different Ways to Add Parentheses | Medium | K 1y 2020 | 1 | FH undated OA (related) |
| 279 | Perfect Squares | Medium | K 1y 2020 | 1 | — |
| 14 | Longest Common Prefix | Easy | K 1y 2020 | 1 | FH ~2019 |
| 108 | Convert Sorted Array to Binary Search Tree | Easy | K 1y 2020 | 1 | — |
| 344 | Reverse String | Easy | K 1y 2020 | 1 | — |
| 21 | Merge Two Sorted Lists | Easy | K 1y 2020 | 1 | — |
| 247 | Strobogrammatic Number II | Medium | K 2y 2020 | 1 | — |
| 628 | Maximum Product of Three Numbers | Easy | K 2y 2020 | 1 | — |
| 143 | Reorder List | Medium | K 2y 2020 | 1 | — |
| 235 | Lowest Common Ancestor of a Binary Search Tree | Easy | K 2y 2020 | 1 | — |
| 189 | Rotate Array | Easy | K 2y 2020 | 1 | — |
| 384 | Shuffle an Array | Medium | K 2y 2020 | 1 | — |
| 144 | Binary Tree Preorder Traversal | Medium | K 2y 2020 | 1 | — |
| 445 | Add Two Numbers II | Medium | K 2y 2020 | 1 | — |
| 173 | Binary Search Tree Iterator | Medium | K 2y 2020 | 1 | — |
| 876 | Middle of the Linked List | Easy | K 2y 2020 | 1 | FH undated (strong) |
| 110 | Balanced Binary Tree | Easy | K 2y 2020 | 1 | — |
| 237 | Delete Node in a Linked List | Easy | K 2y 2020 | 1 | FH 2024 (inf) |
| 160 | Intersection of Two Linked Lists | Easy | K 2y 2020 | 1 | FH 2023 (strong) |
| 7 | Reverse Integer | Easy | K 2y 2020 | 1 | — |
| 23 | Merge k Sorted Lists | Hard | K 2y 2020 | 1 | FH ~2019 |
| 19 | Remove Nth Node From End of List | Medium | K 2y 2020 | 1 | — |

Difficulty labels follow the 2026 data where available. Earlier data labels House Robber and Maximum Subarray "Easy" because LeetCode has since relabelled them ([K alltime](https://raw.githubusercontent.com/krishnadey30/LeetCode-Questions-CompanyWise/master/cisco_alltime.csv)). The notes disagree on the ID for Find Third Transaction: 2986 comes from snehasishroy's ID column, while one aggregator note gave 3150. The repo value is used here.

### Problems that appear only in first-hand reports (not in any scraped tag list)

These come from the dated table above. Most are inferred mappings, so practise the pattern rather than the exact problem.

| LC # | Title | Diff | Latest report | Mapping |
|---|---|---|---|---|
| 209 | Minimum Size Subarray Sum | Medium | Oct 2025, Analyst campus | inferred |
| 2073 | Time Needed to Buy Tickets | Easy | Dec 2025, Code With Cisco'25 | speculative |
| 208 | Implement Trie | Medium | 2025 intern OA; Nov 2023 | inferred |
| 92 | Reverse Linked List II | Medium | Jul 2025, 4.5 YOE | stated |
| 496 / 503 | Next Greater Element I / II | Easy / Medium | Jul 2025, 4.5 YOE | inferred |
| 416 / 494 | Partition Equal Subset Sum / Target Sum | Medium | Feb 2025, CWIP | inferred (loose) |
| 37 | Sudoku Solver | Hard | Feb 2025, CWIP (approach only) | inferred |
| 203 | Remove Linked List Elements | Easy | Dec 2024, intern | inferred |
| 451 | Sort Characters By Frequency | Medium | Oct 2024, intern | weak |
| 322 | Coin Change | Medium | Oct 2024 SDE-2 OA (max variant); Sep 2024 intern | inferred / variant |
| 2294 | Partition Array Such That Maximum Difference Is K | Medium | ~Jul 2024 OA | inferred |
| 365 | Water and Jug Problem | Medium | ~Jul 2024 OA | inferred |
| 875 | Koko Eating Bananas | Medium | Jul 2024, Bengaluru intern | inferred (type only) |
| 701 / 707 | Insert into a BST / Design Linked List | Medium | 2024 intern; 2021 | inferred |
| 1334 | Find the City With the Smallest Number of Neighbors at a Threshold Distance | Medium | Dec 2023, intern | inferred |
| 741 | Cherry Pickup | Hard | Nov 2023, Bangalore | "similar" |
| 664 | Strange Printer | Hard | 2023 Code with Cisco OA | inferred (CF 1132F) |
| 877 | Stone Game | Medium | 2023 OA; 2019-20 | inferred (alt. to 486) |
| 1236 | Web Crawler | Medium | Sep 2023, Webex intern | loose |
| 387 | First Unique Character in a String | Easy | ~Aug 2023, Cloud Apps | speculative |
| 1399 / 2180 | Count Largest Group / Count Integers With Even Digit Sum | Easy | ~Apr 2022 OA | inferred |
| 138 | Copy List with Random Pointer | Medium | ~Mar 2022, SDE2 | inferred |
| 229 | Majority Element II | Medium | Jan 2022, Bangalore G6 | stated |
| 509 | Fibonacci Number | Easy | 2021; Jan 2025 (Go concurrency version) | strong (loose for Go) |
| 103 | Binary Tree Zigzag Level Order Traversal | Medium | Nov 2020, SWE 3 | stated |
| 1197 | Minimum Knight Moves | Medium (premium) | Nov 2020, SWE 3 | stated |
| 1552 | Magnetic Force Between Two Balls | Medium | 2019-20, SDE-1 | inferred |
| 268 | Missing Number (two-missing extension) | Easy | undated, SWE IT | inferred |
| 4 | Median of Two Sorted Arrays | Hard | ~2019, US Senior Backend | stated |

## Cisco's OA filters on DP and graphs while live rounds probe fundamentals

The two stages test different things, and preparing for one does not cover the other. The **campus and intern OA** is remarkably stable across 2021–2025. It runs on HackerRank (occasionally SHL, or Cisco's own recorded IDE) for 60–90 minutes. It pairs **about 40–45 MCQs** covering networking, OS, DBMS, OOP and aptitude with **two coding problems, most often one DP and one graph/BFS, rated Medium to Medium-Hard**. Two candidates who sat the same 2 Sep 2024 national OA each reported that format ([GfG 2025 summer intern](https://www.geeksforgeeks.org/interview-experiences/cisco-summer-internship-interview-experience-off-campus-2025-summer-1/), [GfG intern'24](https://www.geeksforgeeks.org/interview-experiences/cisco-india-interview-experience-software-engineer-intern24/)). Language choice can be restricted. C++ was not offered in a 2023 OA (C, Python and Java only), and again in a 2024 one ([GfG 2023](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-summer-internship-off-campus-2023/)). **Experienced-hire OAs** drop the MCQs and give **3–5 coding problems in about 90 minutes**. The reported problems include House Robber, Spiral Matrix and a string-order check for an SE2 in Nov 2024, and a mix of 2 Easy / 2 Medium / 1 Hard in another thread ([LC 6066363](https://leetcode.com/discuss/interview-experience/6066363/), [GfG SWE II](https://www.geeksforgeeks.org/?p=566128)). Code with Cisco and the Ideathon are a third format: team contests of three problems in about an hour. Their problems run harder, with interval DP and game DP drawn from Codeforces and CSES ([GfG G4 2023](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-g4-code-with-cisco-2023/)).

OA problems tend to be **custom, story-wrapped greedy/DP problems**: apple grouping by weight, water jugs, max-coin change, digit-sum counting. Live rounds tend to use **well-known LeetCode titles directly**, such as Maximum Subarray, Group Anagrams, Reverse Linked List II, LRU Cache, Merge Intervals, 3Sum and Two Sum. The interviewer usually wants the approach explained before the code. A live round typically has one or two Easy/Medium problems. The rest goes to networking theory (OSI, TCP vs UDP, subnetting, "what happens when you type cisco.com"), OS, DBMS and resume projects. One interviewer skipped coding altogether because "the OA already covered it" ([GfG SDE-1](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-1/)). Senior and experienced loops add LLD or concurrency: an API rate limiter, a vending machine, Java multithreading, and Fibonacci over Go channels ([LC 1689868](https://leetcode.com/discuss/interview-experience/1689868/cisco-software-engineer-ii-g6-bangalore-jan-2022-offer/), [LC 6323099](https://leetcode.com/discuss/interview-experience/6323099/)). Cisco Meraki is the clearest sub-pattern. Merge Intervals appears in Meraki reports from 2018, 2019 and 2024, the last as a router-themed variant in London ([LC 217646](https://leetcode.com/discuss/post/217646/cisco-meraki-phone-interview-swe-internship/), [LC 5267869](https://leetcode.com/discuss/interview-experience/5267869/Interview-Experience-at-Cisco-Meraki(SWE-Intern)-(Cisco)/)).

## Twenty problems carry most of the cross-source weight

Counting presence across the four scraped repos, the recent buckets and independent first-hand reports gives a short priority list. **Tier 1** is the problems backed by both recent data and first-hand reports. **LRU Cache (146)** is in the 2025 and Oct 2026 recent buckets and was coded in at least two 2025 interviews. **Maximum Subarray (53)** is in all four repos and was reported in 2020 and 2022 OAs and a 2025 live round. **House Robber (198)** is in all four repos, the 2025 3-month bucket and OAs in 2020 and 2024. **Merge Intervals (56)** is in all four repos and the 2025 6-month bucket, and was asked three times at Meraki. **3Sum (15)** is in all four repos, the 2026 6-month bucket and a 2022 offer loop. **Tier 2** is strong list presence plus some first-hand support: Longest Substring Without Repeating Characters (3), Two Sum (1), Word Search II (212, reported as an OA Hard), Group Anagrams (49), Decode String (394), Reverse Linked List / II (206/92), Spiral Matrix (54) and Sort Colors (75). **Tier 3** is list-heavy problems that skew toward the OA: Longest Palindromic Substring (5), Rotate Image (48), Lucky Numbers in a Matrix (1380), Implement Router (3508), and the fresh 2026 trio Shortest Path with Obstacles Elimination (1293), Contiguous Array (525) and Container With Most Water (11). Linked List Cycle (141) is a useful extra. It sits in the 2025 recent bucket and was asked in a Feb 2025 managerial round ([L 6mo Jun-25](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/a0c0e0fbe798c03e5bb4c46fe9a8573ae4645c39/Cisco/3.%20Six%20Months.csv), [GfG CWIP](https://www.geeksforgeeks.org/interview-experiences/cisco-women-internship-program-cwip-on-campus-2025-2nd-year-summer-internship/)).

At the topic level, linked lists are the most common live-round coding topic, ranging from cycle, middle and intersection to reversal, insertion and the DLL inside an LRU cache. DP and graph BFS dominate the OA. Matrix traversal (48, 54, 498, 1380) is heavily tagged, probably from OAs. The evidence is thin in three ways. The frequency scores are relative within each bucket and never reveal how many reports sit behind them. LeetCode's own Premium company tag returned 403 and could not be checked directly. Reddit returned nothing, and Glassdoor, Blind and most LeetCode Discuss posts were read through search snippets, so many reports above are partial ([liquidslr notes on columns](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/5.%20All.csv)).

## Conclusion

The emptiness of Cisco's 2026 buckets is itself useful information. So few candidates tag Cisco problems that a single report can move a problem to "100", so the recent lists say what one or two people saw, not what Cisco systematically asks. The more reliable predictor is the stable shape of the process. A DP/graph-heavy OA, often story-wrapped and sometimes Hard, decides who gets through. The live rounds then use classic Easy/Mediums as a backdrop for networking, OS and design conversations. Practising the 20-problem priority list plus generic DP and BFS patterns covers more of the realistic surface than chasing the long tail of 134 tagged problems.

What sets Cisco apart is domain flavour, not exotic algorithms. Implement Router, LRU/LFU caches, IP validation, rate limiters, interval merging for routers and Go-channel concurrency all point the same way: Cisco's coding questions lean toward systems problems. A candidate who can explain TCP, subnetting and cache eviction while coding a linked list cleanly is better positioned than one who has memorised Hards. The gap to close before an interview is a 2026 first-hand report naming specific problems. Checking LeetCode's Premium Cisco tag, or asking a recruiter which business unit (Webex, Meraki, Splunk, ThousandEyes) runs the loop, would add more signal than any of the scraped lists.
