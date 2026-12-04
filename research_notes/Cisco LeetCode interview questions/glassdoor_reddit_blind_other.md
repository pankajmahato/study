# Cisco coding interview questions reported on Glassdoor, Reddit, Blind, LeetCode Discuss and prep sites

Research date: 2026-11-23. Cisco Systems only.

**How I got the data.** Glassdoor (403), LeetCode Discuss (403), AmbitionBox (403), Medium (403) and Teamblind (402 paywall) all blocked direct fetches. Most entries below therefore come from search-engine snippets or summaries of those pages, not full-page reads. One LeetCode post (6323099) and one (7526450) were read in full before a read-through proxy was disallowed. The GitHub company-tag mirror (liquidslr) was fully readable. The search tool returned **no Reddit threads** for any Cisco query, so Reddit coverage is nil.

**Dates.** Exact post dates were rarely visible. Where only a LeetCode Discuss post ID is known, the date is an estimate from ID ranges (marked "est."). Mappings to LeetCode numbers are mine unless the source linked the problem.

## Q1. Which Cisco coding questions were reported in 2026, 2025, 2024, 2023 and earlier? (newest first)

### Takeaway
First-hand reports describe easy-to-medium LeetCode-style problems, usually 1-2 per technical round, plus a HackerRank or Cisco-IDE online assessment (OA) of 2-5 problems that sometimes includes a DP or Hard problem. The named problems that show up most are Maximum Subarray (53), LRU Cache (146), House Robber (198) and Word Search II (212). Many reports are vague ("a linked list question", "a DP question").

### Cited Findings (dated list, newest first)

| Date | Role / level | Location | Round | Problem as reported | LeetCode mapping | Source |
|---|---|---|---|---|---|---|
| Posted est. late 2025 / early 2026 (post 7526450). Title says "FY'26" | Winter Intern + FTE, off campus | Not stated (India likely, inferred from "FY'26 winter intern" format) | Technical R1 (2 interviewers) | Design a chat/help system. **No LeetCode coding problem**; the author points to a separate post for the technical details | None (design) | [LeetCode Discuss 7526450](https://leetcode.com/discuss/post/7526450/cisco-fy26-winter-intern-fte-detailed-in-n0hu/) (read in full) |
| Posted est. Oct-Nov 2025 (post 7289660) | SWE (level not visible) | Not visible | Coding round | "Smallest subarray with sum greater than X", solved with a sliding window | **LC 209 Minimum Size Subarray Sum (Medium)**, inferred | [LeetCode Discuss 7289660](https://leetcode.com/discuss/interview-experience/7289660/) (snippet only, 403). Also reported there: the final DP question was hard and interviewers helped |
| Posted est. 2025 (post 7419117). OA held June 2025 | "Code With Cisco'25" Codeathon, Intern + FTE | India (campus codeathon, inferred) | OA, 90 min | Problems not visible in the snippet (**vague**) | n/a | [LeetCode Discuss 7419117](https://leetcode.com/discuss/interview-experience/7419117) (snippet only) |
| 2025-08-01 (Taro listing date) | Software Engineer, New Grad, no offer | United States | OA | "Find occurrences of the largest number in an array" and "print a chessboard pattern". Mostly LC Easy/Medium | No exact LC match. First one is close to HackerRank "Birthday Cake Candles" (inferred). Second is a simple pattern-printing task | [Taro](https://www.jointaro.com/interviews/companies/cisco/experiences/software-engineer-new-grad-united-states-august-1-2025-no-offer-neutral-37eff543/) (snippet only. Fetch got 429) |
| 2025 (Glassdoor review, month not visible) | Not visible | Not visible | OA | OA ran in Cisco's own IDE, was recorded, and included dynamic programming (**vague**) | n/a | [Glassdoor RVW96750334](https://www.glassdoor.co.uk/Interview/Cisco-Interview-E1425-RVW96750334.htm) (snippet only) |
| 2025 (AmbitionBox entries) | Various, campus | India | OA / tech | "Standard Easy/Medium LeetCode", "regex" questions, "small linked list question", "a graph question" (**vague**) | Possibly LC 10 Regular Expression Matching for "regex" (speculative) | [AmbitionBox Cisco](https://www.ambitionbox.com/interviews/cisco-interview-questions/top-questions) (snippet only, 403) |
| Posted est. Jan 2025 (post 6323099) | SDE, Go developer, 3+ yrs exp, no offer | Not stated | R1 DSA | LeetCode Medium "Maximum Subarray" (linked in the post) | **LC 53 Maximum Subarray (Medium)**, stated by source | [LeetCode Discuss 6323099](https://leetcode.com/discuss/interview-experience/6323099/) (read in full) |
| same | same | same | R2 Go coding | Fibonacci program in Go using goroutines and channels | No LC equivalent (concurrency exercise). Loosely LC 509 Fibonacci Number | same |
| Undated (Medium post, likely 2024-2025) | Software Engineer (Go, AWS, REST), offer | Not visible | DSA round | "A LeetCode medium problem based on binary search" (**vague**) | Unknown | [Medium, pr47h4m](https://medium.com/@pr47h4m/my-cisco-interview-experience-from-preparation-to-offer-software-engineer-go-aws-rest-e35a2832e2f4) (snippet only, 403) |
| Glassdoor page about 538 days old at search time (around mid-2025) | Graduate Software Engineer | Not visible | 2 technical rounds | "Implement an LRU cache". Also "2 technical interviews with 2 medium leetcode like questions" | **LC 146 LRU Cache (Medium)** | [Glassdoor Cisco Graduate SWE](https://www.glassdoor.com/Interview/Cisco-Graduate-Software-Engineer-Interview-Questions-EI_IE1425.0,5_KO6,32.htm) (snippet only) |
| Interviews Sept 2024 (post 6146794, titled "Cisco Internship 2026") | Intern (2026 batch), on campus | India (on-campus, inferred) | R1, then senior-engineer panel | R1: a linked-list problem. Panel: a string/modulo problem, explained verbally without code. Plus an aptitude puzzle (**vague**) | Unknown | [LeetCode Discuss 6146794](https://leetcode.com/discuss/post/6146794/cisco-internship-2026-by-anonymous_user-ormq/) (snippet only) |
| 2024 | Intern | India (inferred) | OA | About 40 MCQs (CS fundamentals, networking) plus 2 coding problems: one DP and one graph BFS, medium-hard (**vague**) | Unknown | Search summary of LeetCode Discuss/Naukri; specific URL not isolated (see [LeetCode 6146798](https://leetcode.com/discuss/post/6146798/), [6146267](https://leetcode.com/discuss/post/6146267/)) |
| Undated, about 873 days old (around mid-2024 or earlier) | Cisco Meraki SWE | Not visible | R2 (about 1 hour) | Easy-medium-easy LeetCode-style problems (**vague**) | Unknown | [Blind: Cisco Meraki interview process](https://www.teamblind.com/post/cisco-meraki-interview-process-cjooqkst) (snippet only, paywalled) |
| Undated | OA candidate | Not visible | OA | Word Search II, described as "LC hard on OA" | **LC 212 Word Search II (Hard)** | [Blind: "cisco asking lc hard on oa"](https://www.teamblind.com/post/cisco-asking-lc-hard-on-oa-8lqd4jvp) (402 paywall, snippet only) |
| Undated | Sr SWE | Not visible | Phone screen | 2 LeetCode Mediums. Content depends on business unit (**vague**) | Unknown | [Blind: cisco onsite sr swe role](https://www.teamblind.com/post/cisco-onsite-sr-swe-role-kce7jp36) (snippet only) |
| Undated (post 5546515, est. mid-2024) | Not visible | Not visible | OA | OA of 2 Easy, 2 Medium, 1 Hard (**vague**) | Unknown | [LeetCode Discuss 5546515](https://leetcode.com/discuss/interview-experience/5546515/) (snippet only) |
| Nov 2022 | Software Engineer New Grad, offer (referral) | Bengaluru | OA | An easy coding problem, CS MCQs, and a medium DP problem "similar to Burst Balloons" | **LC 312 Burst Balloons (Hard)** as the base, inferred "similar" | [LeetCode Discuss 2920350](https://leetcode.com/discuss/interview-experience/2920350/Cisco-or-Software-Engineer-New-Grad-or-Bengaluru-or-Nov-2022-OFFER/) (snippet only) |
| 2022 (post 2441554, est. Aug 2022) | SWE | USA | OA | HackerRank, 90 minutes, 3 questions, all LC Medium (**problems not named**) | Unknown | [LeetCode Discuss 2441554](https://leetcode.com/discuss/interview-experience/2441554/) (snippet only) |
| Jan 2022 | Software Engineer II (G6), offer | Bangalore | Technical | Sort an array of 0s, 1s and 2s. LLD: design an API rate limiter | **LC 75 Sort Colors (Medium)**. Rate limiter is LLD (loosely LC 359 Logger Rate Limiter, inferred) | [LeetCode Discuss 1689868](https://leetcode.com/discuss/interview-experience/1689868/cisco-software-engineer-ii-g6-bangalore-jan-2022-offer/) (snippet only) |
| 2021 (post 1384489, about Aug 2021, "on-campus 2022 grad") | New grad, on campus | India (inferred) | OA | Expressive Words (in the post title) | **LC 809 Expressive Words (Medium)** | [LeetCode Discuss 1384489](https://leetcode.com/discuss/interview-question/1384489/cisco-online-assessment-on-campus-2022-grad-expressive-words) (title only) |
| 2021 (post 800878, est. Aug 2020, titled "OA 2021") | OA candidate | Not visible | OA | Problems linked as maximum-subarray and house-robber | **LC 53 Maximum Subarray (Medium)**, **LC 198 House Robber (Medium)** | [LeetCode Discuss 800878](https://leetcode.com/discuss/interview-question/800878/cisco-oa-2021) (snippet only) |
| Older (post 597112, est. 2020) | Not visible | Not visible | HackerRank OA | Older OA format: 1 coding question plus 25 MCQs in 60 minutes (**vague**) | Unknown | [LeetCode Discuss 597112](https://leetcode.com/discuss/post/597112/cisco-interview-process-and-online-hacke-z8hw/) (snippet only) |

**Lower-reliability prep and aggregator claims.** These are not first-hand reports and are undated.
- "Can 2 queens on a chessboard attack each other" and a coin-change variant are listed as Cisco HackerRank problems. Mappings: no exact LC match for the queens question; **LC 322 Coin Change / LC 518 Coin Change II**, inferred. Sources: [interviewfox.ai](https://interviewfox.ai/interview-questions/cisco-hackerrank/), [ophyai](https://ophyai.com/blog/company-guides/cisco-hackerrank-online-assessment).
- "Longest-prefix match for a stream of IPs" appears in a prep guide. It is networking-themed and not verified. Source: search summary of [Lodely](https://www.lodely.com/companies/cisco/online-assessment) / [linkjob.ai](https://www.linkjob.ai/interview-questions/cisco-hackerrank-test/).
- Dataford's 2026 guide lists a look-and-say sequence generator (**LC 38 Count and Say**) and an LFU cache (**LC 460 LFU Cache, Hard**). Source: [dataford.io](https://dataford.io/interview-guides/cisco/software-engineer).
- PrepInsta says the Cisco (campus/codeathon) OA is coding-only now: a team of 3 solves 3 problems in 60 minutes on HackerRank. The same page also shows an older 50-question, 60-90 minute pattern. Source: [PrepInsta Cisco](https://prepinsta.com/cisco/).

### Inferences
- The India campus/codeathon pipeline (FY'26 intern, Codeathon'25) is now resume- and design-heavy in interviews, and the OA does the DSA filtering.
- US and experienced-hire loops ask 1-2 LC Mediums per round. Classic problems (53, 146, 209, 75) dominate the named reports.
- Go-focused teams add concurrency coding exercises (goroutines and channels) that have no LeetCode equivalent.

### Gaps
- No Reddit threads came back for any Cisco query (r/leetcode, r/cscareerquestions, r/csMajors). Reddit is uncovered.
- Glassdoor, Blind, AmbitionBox, Medium and most LeetCode Discuss pages were blocked (403/402). Exact post dates, levels and locations are missing for most entries, and individual Glassdoor question lists for 2026 could not be read.
- I found no verified first-hand 2026 report that names a specific LeetCode problem.

## Q2. Do any sites show Cisco's top problems with frequencies or recency windows?

### Takeaway
Yes. The GitHub mirror **liquidslr/leetcode-company-wise-problems** has Cisco CSVs split by recency window, and its Cisco folder was last updated **2026-10-21**. In it, the 3-month window contains only LRU Cache, and the 6-month window adds 1293, 525 and 11. CodeJeet and InterviewSolver publish similar frequency lists but give no date or window.

### Cited Findings
**liquidslr/leetcode-company-wise-problems, Cisco.** Commit history for the Cisco path: 2026-10-21 "Update Problem [Oct 20]", 2026-08-16, and 2025-06-20 ([GitHub API commits](https://api.github.com/repos/liquidslr/leetcode-company-wise-problems/commits?path=Cisco&per_page=3)). Frequency is a relative score where 100 is the most frequent.

- **Last 3 months** ([CSV](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/2.%20Three%20Months.csv)):

| Problem | Difficulty | Frequency |
|---|---|---|
| LC 146 LRU Cache | Medium | 100 |

- **Last 6 months** ([CSV](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/3.%20Six%20Months.csv)):

| Problem | Difficulty | Frequency |
|---|---|---|
| LC 146 LRU Cache | Medium | 100 |
| LC 1293 Shortest Path in a Grid with Obstacles Elimination | Hard | 87.8 |
| LC 525 Contiguous Array | Medium | 87.8 |
| LC 11 Container With Most Water | Medium | 87.8 |

- **More than 6 months**, top entries ([CSV](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/4.%20More%20Than%20Six%20Months.csv)): Collect Coins in a Tree (LC 2603, Hard) 100; Longest Palindromic Substring (5, M) 91.4; House Robber (198, M) 85.6; Word Search II (212, H) 83.6; Implement Router (LC 3508, M) 72.6; Power Grid Maintenance (LC 3607, M) 72.6; Rotate Image (48, M) 70.7; Lucky Numbers in a Matrix (1380, E) 70.7; Longest Substring Without Repeating Characters (3, M) 70.7; Spiral Matrix (54, M) 68.5; Fizz Buzz (412, E) 63.5; Diagonal Traverse (498, M) 63.5; Maximum Subarray (53), LRU Cache (146), Edit Distance (72), Minimum Time to Collect All Apples in a Tree (1443) 60.4 each; Valid Parentheses (20) 56.7; Two Sum (1), Linked List Cycle (141), Max Points on a Line (149, H), Happy Number (202), Add Two Numbers (2), Remove Duplicates from Sorted Array (26), Decode String (394) 52.3 each; Merge Intervals (56), Maximum Difference Between Increasing Elements (2016), Best Time to Buy and Sell Stock (121), Number of Islands (200), Merge Sorted Array (88), Reverse Linked List (206) 46.5 each.
- **All-time**, top 40 ([CSV](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/5.%20All.csv)): the same core as above, plus Sum of k-Mirror Numbers (2081, H), Minimum Cost to Make Array Equal (2448, H), Number of Valid Words in a Sentence (2047, E), Number of Equal Count Substrings (2067, M), Find the Largest Area of Square Inside Two Rectangles (3047, M), Check if Binary String Has at Most One Segment of Ones (1784, E), Minimum Sensors to Cover Grid (LC 3648, M), 3Sum (15), Insert Delete GetRandom O(1) (380) and Group Anagrams (49).
- LeetCode numbers for the newer problems (2603, 3508, 3607, 3648, 3047, 2081) are from my own knowledge of the LC catalogue, not from the CSV, which gives titles and links only.

**CodeJeet** ([codejeet.com/company/cisco](https://codejeet.com/company/cisco)) lists 87 Cisco problems (24 Easy, 50 Medium, 13 Hard) with an undated "Frequency %". Top entries: Longest Palindromic Substring 100; House Robber 98.1; Predict the Winner (486) 98.1; Lucky Numbers in a Matrix 84.8; Rotate Image 84.8; Spiral Matrix 84.1; Fizz Buzz 69.8; LRU Cache 66.8; Snakes and Ladders (909) 66.8; Number of Valid Words in a Sentence 66.8; Max Diff Increasing Elements 65.1; Merge Intervals 65.1; Find Third Transaction (SQL, LC 3150) 65.1; Implement Router 63.2; Word Search II 63.2; Maximum Subarray 63.2; then Stone Game (877), Cherry Pickup (741) and Trapping Rain Water (42) further down.

**Other frequency lists:**
- InterviewSolver, StealthCoder and a "LeetCompass" lovable.app page publish similar 87-problem Cisco lists ([interviewsolver](https://interviewsolver.com/interview-questions/cisco), [stealthcoder](https://www.stealthcoder.app/companies/cisco)). The LeetCompass page returned 404.
- The older hxu296 "leetcode-company-wise-problems-2022" repo (May 2022 snapshot) has per-company occurrence counts ([ecosyste.ms listing](https://awesome.ecosyste.ms/projects/github.com%2Fhxu296%2Fleetcode-company-wise-problems-2022)). I did not read its Cisco file.
- A LeetCode Discuss post titled "CISCO Past Interview problems list" exists ([3774160](https://leetcode.com/discuss/interview-question/3774160/CISCO-Past-Interview-problems-list/), est. mid-2023) but returned 403.

### Inferences
- The recency windows suggest LRU Cache is the single most-reported current Cisco problem (late 2026). Grid BFS with state (1293), prefix-sum hashing (525) and two pointers (11) appear in the last 6 months.
- Several high-frequency items are recent LeetCode contest problems: Implement Router 3508, Power Grid Maintenance 3607, Minimum Sensors 3648, Collect Coins 2603. Their presence may come from people tagging OA problems that resemble contest questions, or from LeetCode's company-tag noise, so treat them with caution.
- "Implement Router" and "Power Grid Maintenance" fit Cisco's networking theme, which may explain the tagging. This is speculation.

### Gaps
- LeetCode's own Premium Cisco tag page could not be checked because it is paywalled.
- The liquidslr "Thirty Days" Cisco CSV was not fetched.
- CodeJeet's frequency basis and date are undisclosed.

## Q3. Which problems recur across sources?

### Takeaway
The strongest cross-source signals are LRU Cache (146), Maximum Subarray (53), House Robber (198) and Word Search II (212). Each appears both in first-hand reports and in the frequency lists.

### Cited Findings
- **LC 146 LRU Cache (Medium).** Reported in: Glassdoor Graduate SWE report ([Glassdoor](https://www.glassdoor.com/Interview/Cisco-Graduate-Software-Engineer-Interview-Questions-EI_IE1425.0,5_KO6,32.htm)). Ranked: #1 in liquidslr's 3-month and 6-month windows ([CSV](https://raw.githubusercontent.com/liquidslr/leetcode-company-wise-problems/main/Cisco/2.%20Three%20Months.csv)), #8 on CodeJeet ([CodeJeet](https://codejeet.com/company/cisco)). Dataford also lists the LFU variant ([Dataford](https://dataford.io/interview-guides/cisco/software-engineer)).
- **LC 53 Maximum Subarray (Medium).** Reported in: the Go SDE R1 report ([LC 6323099](https://leetcode.com/discuss/interview-experience/6323099/)) and the 2021 OA post ([LC 800878](https://leetcode.com/discuss/interview-question/800878/cisco-oa-2021)). Ranked: liquidslr all-time 62.6 and CodeJeet 63.2.
- **LC 198 House Robber (Medium).** Reported in: the 2021 OA post ([LC 800878](https://leetcode.com/discuss/interview-question/800878/cisco-oa-2021)). Ranked: #3 all-time on liquidslr and #2 on CodeJeet.
- **LC 212 Word Search II (Hard).** Reported in: a Blind OA post ([Blind](https://www.teamblind.com/post/cisco-asking-lc-hard-on-oa-8lqd4jvp)). Ranked: #4 all-time on liquidslr and 63.2 on CodeJeet.
- **List-only recurrences** (appear on both frequency lists, no first-hand report found): Longest Palindromic Substring (5), Rotate Image (48), Spiral Matrix (54), Lucky Numbers in a Matrix (1380), Fizz Buzz (412), Merge Intervals (56), Implement Router (3508), Two Sum (1), Valid Parentheses (20), Linked List Cycle (141), Happy Number (202), Max Points on a Line (149).
- **DP in the OA** recurs as a vague theme across several reports: Burst Balloons-like problem in 2022 ([LC 2920350](https://leetcode.com/discuss/interview-experience/2920350/Cisco-or-Software-Engineer-New-Grad-or-Bengaluru-or-Nov-2022-OFFER/)), a 2025 Glassdoor OA with DP ([Glassdoor](https://www.glassdoor.co.uk/Interview/Cisco-Interview-E1425-RVW96750334.htm)), and a 2024 intern OA with one DP and one BFS problem.

### Inferences
- A practical Cisco prep core: 146, 53, 198, 212, 5, 3, 48, 54, 56, 209, 75, 1293, 525, 11, plus one networking-flavoured design problem (Implement Router 3508, an LRU/LFU cache, or a rate limiter).
- Matrix-manipulation easy/medium problems (48, 54, 498, 1380) show up a lot on the frequency lists, which suggests they come from OAs.

### Gaps
- Sample sizes are small, and no source lets me count recurrences quantitatively beyond the frequency scores.
- Without Glassdoor and Blind full text, recurrence among recent (2025-2026) first-hand reports is under-measured.
