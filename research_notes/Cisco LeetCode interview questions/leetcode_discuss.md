# Cisco coding-interview questions reported on LeetCode Discuss (dated, newest first)

**How this was gathered.** WebFetch on leetcode.com/discuss returned HTTP 403 for every post, and a direct GraphQL call was blocked. Post contents therefore come from three secondary sources:
- search-engine snippets of the LeetCode posts;
- the codingkaro.in mirror, which indexes LeetCode Discuss Cisco posts with dates and question titles ([codingkaro Cisco index](https://www.codingkaro.in/jobs-internships/leetcode-interview-experience/Cisco));
- GeeksforGeeks copies, where they exist.

**Data caveats.**
- Where a date is marked "~", it is my estimate from the LeetCode post ID sequence, not a date shown on the page.
- LeetCode problem mappings are my inference unless the post itself named or linked the problem.
- Difficulty labels are LeetCode's official ones.

## What problems were reported in Cisco interview posts, by year (newest first)?

### Takeaway
I found no LeetCode Discuss post with a clearly 2026 interview date. The newest posts are from late 2025 and early 2026 and come mostly from India campus pipelines (Code with Cisco, Winter Intern + FTE). Coding content across 2019–2025 is consistently LeetCode Easy/Medium:
- linked-list manipulation;
- arrays and subarrays (Kadane, sliding window);
- strings and hashing (Group Anagrams);
- stack (Next Greater Element);
- trees (zigzag traversal);
- intervals (Merge Intervals, especially at Meraki).

The live rounds also weigh networking, OS and DBMS fundamentals heavily.

### Cited Findings

**2026 (posted)**
- **~Jan 2026 post (est. from "about 301 days old" in search results); Cisco FY'26 Winter Intern + FTE; India, off-campus via Code with Cisco.** Three elimination rounds: Technical, Managerial+Technical, HR. The technical round had two interviewers with 15+ years at Cisco. It covered an intro, the candidate's summer internship and an AI project, and ended with a design question on a "chat or helping system". No specific LeetCode problem was reported, so treat the coding content as vague. — [LeetCode 7526450](https://leetcode.com/discuss/post/7526450/cisco-fy26-winter-intern-fte-detailed-in-n0hu/)

**2025**
- **17 Dec 2025; Code With Cisco'25 Codeathon (Intern + FTE); India.** Process:
  - 90-min OA on 24 Jun 2025;
  - a 2-day hackathon;
  - an interview day on 6 Aug 2025 with four interview rounds.

  Reported question titles: "Printer Process Scheduling", "Monte Carlo Puzzle", "Recursion + DFS Puzzle", plus behavioural and Cisco-products questions. The descriptions are vague, so there is no confident LeetCode mapping. "Printer Process Scheduling" may resemble a queue-simulation problem such as LC 2073 Time Needed to Buy Tickets (Easy), but that is speculative. — [LeetCode 7419117](https://leetcode.com/discuss/post/7419117/code-with-cisco25-codeathon-interview-in-vzuy/); [codingkaro](https://www.codingkaro.in/jobs-internships/leetcode-interview-experience/Cisco)
- **21 Oct 2025; Analyst (campus, with a group discussion round).** DSA questions:
  - "Smallest subarray with sum greater than X". Inferred mapping: LC 209 Minimum Size Subarray Sum (Medium), with a strict ">" variant.
  - "Minimum Platforms for Trains". This is a GfG classic, not on LeetCode. The closest LeetCode problem is LC 253 Meeting Rooms II (Medium, premium) (inferred).
  - CS fundamentals and many behavioural questions.
  — [LeetCode 7289660](https://leetcode.com/discuss/interview-experience/7289660/); [codingkaro](https://www.codingkaro.in/jobs-internships/leetcode-interview-experience/Cisco)
- **26 Jul 2025; experienced hire (4.5 YOE), title "Ghosted"; location not stated.** Process: a 5-question OA, then a recruiter call, two technical rounds on the same day, and an HM round. The candidate was then ghosted. Coding problems:
  - "Next Greater Element to Right", mapped to LC 496 Next Greater Element I (Easy) or LC 503 II (Medium) (inferred);
  - "Group Anagrams", LC 49 (Medium);
  - "Reverse Linked List II", LC 92 (Medium; codingkaro labels it Hard).
  — [LeetCode 7007627](https://leetcode.com/discuss/interview-experience/7007627); [codingkaro](https://www.codingkaro.in/jobs-internships/leetcode-interview-experience/Cisco)
- **24 Jan 2025; SDE (3 YOE); location not stated.** Process: an HM phone screen (resume deep-dive), two coding rounds and a managerial round. Content:
  - Coding: "Maximum Subarray", LC 53 (Medium), which the post links directly. Also "Fibonacci with Go routines and channels", a concurrency exercise with no LeetCode equivalent.
  - Theory: SSH vs TLS, inner vs outer join, DB transactions.
  - Outcome: rejected; the team picked a candidate with direct stack experience.
  — [LeetCode 6323099](https://leetcode.com/discuss/interview-experience/6323099/); [codingkaro](https://www.codingkaro.in/jobs-internships/leetcode-interview-experience/Cisco)

**2024**
- **14 Dec 2024 (three near-duplicate posts); Software Engineer Intern (Summer 2026 internship, on-campus, India).** Process:
  - OA in Sep 2024 with about 40 MCQs, heavy on networking. One copy says the OA coding had a DP problem and a graph BFS problem, both "Medium-Hard".
  - Three elimination rounds on Webex. Round 1 coding was linked-list deletion and reversal: LC 206 Reverse Linked List (Easy) and LC 237/203 deletion (Easy) (inferred).
  - A Senior Engineer panel covering OOP, networks and DBMS.
  - HR questions such as "father's education" and stipend/location expectations.
  — [LeetCode 6146798](https://leetcode.com/discuss/interview-experience/6146798/); [LeetCode 6146794](https://leetcode.com/discuss/post/6146794/cisco-internship-2026-by-anonymous_user-ormq/); [LeetCode 6146267](https://leetcode.com/discuss/post/6146267/)
- **Nov 2024; Software Engineer 2; OA.** Three Easy–Medium questions:
  - a string-ordering check (vague);
  - a problem the post links to House Robber, LC 198 (Medium);
  - a problem the post links to Spiral Matrix, LC 54 (Medium).
  — [LeetCode 6066363](https://leetcode.com/discuss/interview-experience/6066363/)
- **~Oct 2024; SDE-2 (2 YOE); OA.** Two problems:
  - A "basic sliding window easy question" (vague).
  - A coin-change variant asking for the *maximum* number of coins instead of the minimum. This is related to LC 322 Coin Change (Medium); the variant is not on LeetCode.
  — [LeetCode 5908835](https://leetcode.com/discuss/interview-question/5908835/Cisco-or-SDE-2-or-OA-or-2-yr-exp/)
- **~Jul–Aug 2024; Cisco OA (role not stated); HackerRank, 90 min.** Two problems:
  - "Given an array of weights of each apple and max weight diff, how many groups of apple can be formed". This is a sort-plus-greedy grouping problem. Closest LeetCode problem: LC 2294 Partition Array Such That Maximum Difference Is K (Medium) (inferred).
  - A water-jug problem about reaching target volumes. Maps to LC 365 Water and Jug Problem (Medium) (inferred).
  — [LeetCode 5546515](https://leetcode.com/discuss/interview-question/5546515/Cisco-OA/)
- **~Jun 2024; Cisco Meraki SWE Intern; London.** The focus was networking theory (subnetting, routers) plus C and OS questions. The coding problem was a router-themed interval problem similar to merging overlapping intervals: LC 56 Merge Intervals (Medium) (inferred). — [LeetCode 5267869](https://leetcode.com/discuss/interview-experience/5267869/Interview-Experience-at-Cisco-Meraki(SWE-Intern)-(Cisco)/)
- **~Mar 2024; Cisco Data Engineer post.** The search snippet contained no problem details. — [LeetCode 4860007](https://leetcode.com/discuss/post/4860007/)
- **Related non-LeetCode report: 1 Jul 2024; Software Engineer Intern; Bengaluru (after Code with Cisco); no offer.** Two technical rounds and one HR round. Coding was "LeetCode medium binary search over solution space", for example LC 875 Koko Eating Bananas (Medium) (inferred type). — [Taro](https://www.jointaro.com/interviews/companies/cisco/experiences/software-engineer-intern-bengaluru-july-1-2024-no-offer-negative-7b4f6f8a/)

**2023**
- **16 Dec 2023; intern (third-year student); India.** Four rounds: OA, OOPS/DSA, managerial, and system design/networking. Topics:
  - a bit-manipulation problem (vague);
  - a Floyd–Warshall all-pairs shortest-path problem, closest to LC 1334 Find the City With the Smallest Number of Neighbors at a Threshold Distance (Medium) (inferred);
  - string, linked-list and binary-search problems (vague);
  - networking: TCP/UDP, the three-way handshake, routers vs switches;
  - system design: Netflix.
  — [LeetCode 4411641](https://leetcode.com/discuss/interview-experience/4411641/); [codingkaro](https://www.codingkaro.in/jobs-internships/leetcode-interview-experience/Cisco)
- **~Nov 2023; SWE (Intern + FTE); Bangalore; offer (Code with Cisco participant).** Problems:
  - a DP problem similar to Cherry Pickup, LC 741 (Hard) (post says "similar");
  - "Design the dictionary" / dictionary autocomplete, likely a trie, LC 208 Implement Trie (Medium) (inferred);
  - "what happens when you type cisco.com in a browser".
  — [LeetCode 4264700](https://leetcode.com/discuss/post/4264700/Cisco-or-SWE-(Intern-+-FTE)-or-Banglore-Offer/)
- **13 Nov 2023; Technical Consulting Engineer (0 YOE); Bengaluru; offer.** Networking only: OSI model, ports, TCP connection. No coding was reported. — [LeetCode 4282163](https://leetcode.com/discuss/interview-experience/4282163/); [codingkaro](https://www.codingkaro.in/jobs-internships/leetcode-interview-experience/Cisco)
- **24 Oct 2023; SDE Intern (network/embedded/application); India; rejected (tier-3).** OA, a technical round (projects, OS, problem solving) and a managerial round. The main item was an inventory/delivery application system design. No specific LeetCode problem was reported. — [LeetCode 4202678](https://leetcode.com/discuss/interview-experience/4202678/Cisco-or-SDE-Intern-Interview-Experience-or-Rejected-(Tier-3-Student)/)

**2022**
- **Nov 2022; Software Engineer New Grad; Bengaluru; offer.** Problems:
  - a medium DP problem similar to Burst Balloons, LC 312 (Hard) (post says "similar");
  - an easy implementation problem (vague);
  - a medium bit-manipulation problem (vague).

  The candidate gave the approach first, then the code. — [LeetCode 2920350](https://leetcode.com/discuss/interview-experience/2920350/Cisco-or-Software-Engineer-New-Grad-or-Bengaluru-or-Nov-2022-OFFER/)
- **~Dec 2022; Software Engineer; Bengaluru.** The search snippet contained no problem details. — [LeetCode 2907060](https://leetcode.com/discuss/post/2907060/cisco-software-engineer-bengaluru-by-ano-gob5/)
- **~Apr 2022; SDE-1 OA on SHL.** Three problems:
  - Decode String, LC 394 (Medium);
  - Maximum Subarray, LC 53 (Medium);
  - a digit-sum counting problem, possibly LC 1399 Count Largest Group (Easy) or LC 2180 Count Integers With Even Digit Sum (Easy) (inferred; description vague).
  — [LeetCode 1908439](https://leetcode.com/discuss/interview-question/1908439/cisco-oa-sde-1)
- **~Mar 2022; SDE2; offer.** Problems:
  - "LeetCode-standard" 3Sum, LC 15 (Medium);
  - a linked list with random pointers, LC 138 Copy List with Random Pointer (Medium) (inferred).
  — [LeetCode 1829106](https://leetcode.com/discuss/interview-question/1829106/cisco-sde2-2022-offer)
- **15 Mar 2022 (date in the URL slug); Software Engineer 1; USA.** Search snippet only, with no problem details. — [LeetCode 1956829](https://leetcode.com/discuss/post/1956829/cisco-software-engineer-1-usa-31522/)
- **~Feb 2022; Cisco Systems OA on HackerRank, titled "easy-medium".** — [LeetCode 1816650](https://leetcode.com/discuss/interview-question/1816650/cisco-systems-inc-oa-hackerrank-easy-medium/)
- **Jan 2022; Software Engineer II (G6); Bangalore; offer.** Content:
  - Coding: sort 0s/1s/2s, LC 75 Sort Colors (Medium) (inferred); Longest Substring Without Repeating Characters, LC 3 (Medium); a variant of Insert Delete GetRandom O(1), LC 380 (Medium); Majority Element II, LC 229 (Medium).
  - LLD: an API rate limiter.
  - Java: static/transient, synchronized, thread safety.
  — [LeetCode 1689868](https://leetcode.com/discuss/interview-experience/1689868/cisco-software-engineer-ii-g6-bangalore-jan-2022-offer/)

**2021**
- **Dec 2021 (OA Oct 2021); Software Engineer; Bangalore; accepted.** Process:
  - HackerRank OA with 15 MCQs (networks, DB, embedded) and two medium coding questions (not named).
  - Technical round: networking (TCP/UDP, ping), vending-machine design, and one easy frequency-map coding question with follow-ups (vague).
  - Linux and DevOps questions.
  — [LeetCode 1645339](https://leetcode.com/discuss/post/1645339/cisco-software-engineer-bangalore-december-2021-accept/)
- **Oct 2021; SDE 3; Bengaluru; rejected.** The snippet notes the interviews ran on Webex; no problems were captured. — [LeetCode 1498773](https://leetcode.com/discuss/interview-experience/1498773/cisco-sde-3-bengaluru-october-2021-result-rejected)
- **~Aug 2021; Cisco OA; India.** 60 min: one coding question plus 25 MCQs (OS, OOPS, CN, maths). The coding question "closely matched" Expressive Words, LC 809 (Medium). — [LeetCode 1381430](https://leetcode.com/discuss/interview-experience/1381430/)
- **~Sep 2021 and ~2021: further OA threads.** Snippets only, with no confirmed problems. — [LeetCode 1455524](https://leetcode.com/discuss/post/1455524/cisco-online-assesment-by-anonymous_user-c17b/); [LeetCode 1486604](https://leetcode.com/discuss/interview-experience/1486604/); [LeetCode 1010598](https://leetcode.com/discuss/interview-question/1010598/cisco-oa-test)
- **~Feb 2021; "Cisco internship question & process".** No details captured. — [LeetCode 1059030](https://leetcode.com/discuss/interview-experience/1059030/cisco-intership-quesstion-process/)
- **~Jan 2021; Software Engineer 3 (Grade 08); Bangalore.** No details captured. — [LeetCode 1007486](https://leetcode.com/discuss/post/1007486/cisco-software-engineer-3grade-08-bangaloreindia-morgan-stanleymanager-bangaloreindia/)

**2020 and earlier**
- **Nov 2020; Software Engineer 3; Bangalore; offer.** Process:
  - OA: one LC medium (not recalled) and one React.js UI question.
  - Round 1: one medium and one easy problem, including Minimum Knight Moves, LC 1197 (Medium, premium).
  - Rounds 2 and 3: Binary Tree Zigzag Level Order Traversal, LC 103 (Medium).
  - A fitment round. The process took 15–20 days.

  Another 2020 summary mentions a Java multithreading exercise in the virtual onsite. — [LeetCode 938848](https://leetcode.com/discuss/interview-experience/938848/cisco-software-engineer-3-bangalore-nov-2020-offer); [GfG copy](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineer-3/)
- **~2020; "Cisco interview process and online HackerRank assessment".** No details captured. — [LeetCode 597112](https://leetcode.com/discuss/post/597112/cisco-interview-process-and-online-hacke-z8hw/)
- **~2020; "Cisco Interview Experience".** No details captured. — [LeetCode 823056](https://leetcode.com/discuss/post/823056/cisco-interview-experience/)
- **~late 2019; Cisco Meraki post.** Snippet only; it is part of the Meraki interval pattern described below. — [LeetCode 450831](https://leetcode.com/discuss/post/450831/Cisco-Meraki/)
- **Sep 2019; SWE; US; no offer.** The coding went fine; the candidate struggled on networking and OS fundamentals. No problems were named in the snippet. — [LeetCode 389677](https://leetcode.com/discuss/interview-experience/389677/)
- **Jun 2019; Cisco Meraki Full-Stack SE; San Francisco; rejected.** Phone screen 1 was a recruiter; phone screen 2 was Merge Intervals, LC 56 (Medium). The onsite had a director chat, pair coding, a code-review discussion and a recruiter round. — [LeetCode 347384](https://leetcode.com/discuss/post/347384/cisco-meraki-full-stack-se-sfo-june-2019-reject/)
- **~2019 (date not shown); Senior Software Engineer – Backend; US (inferred).** The post lists four problems:
  - Median of Two Sorted Arrays, LC 4 (Hard);
  - Two Sum, LC 1 (Easy);
  - Longest Common Prefix, LC 14 (Easy);
  - Merge k Sorted Lists, LC 23 (Hard).

  The numbering skips an item, so one question may have been omitted. — [LeetCode 297403](https://leetcode.com/discuss/post/297403/cisco-senior-software-engineer-backend/)
- **~Sep 2018; Cisco Meraki SWE Internship phone interview; San Francisco.** CoderPad: Merge Intervals, LC 56 (Medium), "combine all intervals that overlap". — [LeetCode 217646](https://leetcode.com/discuss/post/217646/cisco-meraki-phone-interview-swe-internship/)

### Inferences
- Problem names that recur across several independent posts: Merge Intervals (LC 56; three Meraki posts, 2018–2024), Maximum Subarray (LC 53; OA 2022 and live round 2025), linked-list reversal (LC 206/92; 2024 intern and 2025 experienced), and DP problems "similar to" a LeetCode Hard (Cherry Pickup, Burst Balloons).
- Most India campus posts (2023–2026) put little weight on hard DSA. The rounds stress resume, projects, networking, OS, DBMS and behavioural questions, often with a basic linked-list or array problem.

### Gaps
- I could not open any LeetCode post directly (HTTP 403). Details come from snippets and mirrors, so some posts have only partial question lists. Posts marked "no details captured" may contain problems.
- I found no LeetCode Discuss post with a confirmed 2026 interview date. The codingkaro index showed only 10 of 16 Cisco posts; the remaining 6 were hidden behind "Show More".
- I found no Webex, ThousandEyes or Splunk-labelled Cisco posts.

## What appears in Cisco online assessments vs live rounds?

### Takeaway
Cisco OAs run mostly on HackerRank, with one SHL report:
- campus OAs: 60–90 min, usually 1–3 coding questions plus a large block of MCQs (networking, OS, DBMS, OOP, maths);
- experienced-hire OAs: often 3–5 coding questions in 90 min, Easy–Medium with an occasional Hard, and no MCQs mentioned.

Live rounds use 1–2 LeetCode Easy/Medium problems, often classic problems by name, mixed with heavy CS-fundamentals, LLD/system-design and resume discussion.

### Cited Findings
- **Campus OA.** HackerRank, 2 coding questions plus about 40 MCQs (India intern, Sep 2024). The coding was judged LeetCode Medium-Hard, and an interviewer follow-up was a coin-denominations problem. — [GfG Intern 2024](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-internship-2024/)
- **Campus OA.** About 40 MCQs, networking-heavy; coding was a DP and a graph-BFS problem, both Medium-Hard (2024 on-campus). — [LeetCode 6146267](https://leetcode.com/discuss/post/6146267/)
- **Campus OA.** 60 min, one coding question (≈ LC 809 Expressive Words) plus 25 MCQs. — [LeetCode 1381430](https://leetcode.com/discuss/interview-experience/1381430/)
- **OA.** HackerRank, 15 MCQs plus 2 medium coding questions (Oct 2021). — [LeetCode 1645339](https://leetcode.com/discuss/post/1645339/cisco-software-engineer-bangalore-december-2021-accept/)
- **Experienced-hire OA.** 5 questions (4.5 YOE, 2025). — [LeetCode 7007627](https://leetcode.com/discuss/interview-experience/7007627)
- **SWE2 OA.** 3 Easy–Medium questions: string-order check, House Robber, Spiral Matrix (Nov 2024). — [LeetCode 6066363](https://leetcode.com/discuss/interview-experience/6066363/)
- **OA.** 90 min on HackerRank: apple grouping by max weight difference, and the water-jug problem (2024). — [LeetCode 5546515](https://leetcode.com/discuss/interview-question/5546515/Cisco-OA/)
- **SDE-2 OA.** A sliding-window warm-up, then a max-coins coin-change variant. — [LeetCode 5908835](https://leetcode.com/discuss/interview-question/5908835/Cisco-or-SDE-2-or-OA-or-2-yr-exp/)
- **SDE-1 OA on SHL.** Decode String, Maximum Subarray, and a digit-sum count. — [LeetCode 1908439](https://leetcode.com/discuss/interview-question/1908439/cisco-oa-sde-1)
- **IPv4 validation (solved with regex) and a bitmask DP problem.** Search snippets for Cisco OA threads report both, but I could not tell which specific post they came from. — [search across LeetCode OA threads, e.g. 1816650](https://leetcode.com/discuss/interview-question/1816650/cisco-systems-inc-oa-hackerrank-easy-medium/) (attribution uncertain)
- **Live rounds (Bangalore G6, Jan 2022).** Sort Colors, LC 3, an LC 380 variant and LC 229, plus an API rate limiter LLD and Java concurrency. — [LeetCode 1689868](https://leetcode.com/discuss/interview-experience/1689868/cisco-software-engineer-ii-g6-bangalore-jan-2022-offer/)
- **Live rounds (SDE, 2025).** Maximum Subarray, Go-channels Fibonacci, SSH vs TLS, SQL joins. — [LeetCode 6323099](https://leetcode.com/discuss/interview-experience/6323099/)
- **Live rounds (SE3, 2020).** Minimum Knight Moves and Zigzag Level Order. — [LeetCode 938848](https://leetcode.com/discuss/interview-experience/938848/cisco-software-engineer-3-bangalore-nov-2020-offer)
- **Glassdoor (Bengaluru, Aug 2025).** One candidate called the OA "very hard", with one LeetCode Hard (third-party, not LeetCode). — [Glassdoor](https://www.glassdoor.ca/Interview/Cisco-Interview-E1425-RVW99961944.htm)
- **Third-party 2026 guide.** It claims HackerRank, 60–90 min, 2–3 coding questions plus many MCQs, with networking MCQs weighted most. The source is promotional, so treat it with caution. — [DEV Community](https://dev.to/net_programhelp_e160eef28/cisco-hackerrank-online-assessment-2026-real-questions-preparation-guide-4e21)

### Inferences
- OA problems tend to be less "named-classic" and more custom, story-wrapped greedy/DP problems (apple grouping, water jug, max coins, digit sums). Live rounds tend to use well-known LeetCode titles directly (LC 53, 49, 92, 103, 56, 15, 4, 23).
- The OA format appears to differ by pipeline: campus OAs are MCQ-heavy with 1–2 coding questions, while experienced OAs have 3–5 coding questions and no MCQ mention.

### Gaps
- No post gave verbatim HackerRank problem statements for 2025–2026 OAs. Exact constraints and inputs are unknown.
- The source post for the IPv4-validation OA report is unconfirmed.

## Which problems and topics recur across many posts?

### Takeaway
- **Most recurring topics:** linked lists, arrays/subarrays (Kadane, sliding window), strings and hashing, intervals (Meraki), and DP. Trees, bit manipulation and graphs come next.
- **Networking fundamentals** (OSI, TCP/UDP, the three-way handshake, subnetting, routers vs switches, "type cisco.com in a browser") appear in nearly every campus post and many experienced posts, usually as theory rather than coding.

### Cited Findings
- **Linked lists:** Reverse Linked List II (2025); delete and reverse (2024 intern, three posts); Copy List with Random Pointer (2022); unspecified linked-list problems (2023). — [7007627](https://leetcode.com/discuss/interview-experience/7007627); [6146798](https://leetcode.com/discuss/interview-experience/6146798/); [1829106](https://leetcode.com/discuss/interview-question/1829106/cisco-sde2-2022-offer); [4411641](https://leetcode.com/discuss/interview-experience/4411641/)
- **Arrays/subarrays:** Maximum Subarray (2022 OA, 2025 live); smallest subarray with sum > X (2025); 3Sum (2022); Sort Colors and Majority Element II (2022); Spiral Matrix (2024). — [6323099](https://leetcode.com/discuss/interview-experience/6323099/); [1908439](https://leetcode.com/discuss/interview-question/1908439/cisco-oa-sde-1); [7289660](https://leetcode.com/discuss/interview-experience/7289660/); [1689868](https://leetcode.com/discuss/interview-experience/1689868/cisco-software-engineer-ii-g6-bangalore-jan-2022-offer/); [6066363](https://leetcode.com/discuss/interview-experience/6066363/)
- **Strings/hashing:** Group Anagrams (2025); Longest Substring Without Repeating Characters (2022); Decode String (2022); Expressive Words (2021); Longest Common Prefix (~2019); frequency-map question (2021). — [7007627](https://leetcode.com/discuss/interview-experience/7007627); [1689868](https://leetcode.com/discuss/interview-experience/1689868/cisco-software-engineer-ii-g6-bangalore-jan-2022-offer/); [1908439](https://leetcode.com/discuss/interview-question/1908439/cisco-oa-sde-1); [1381430](https://leetcode.com/discuss/interview-experience/1381430/); [297403](https://leetcode.com/discuss/post/297403/cisco-senior-software-engineer-backend/)
- **Intervals:** Merge Intervals in Meraki posts from 2018, 2019 and 2024 (London router-themed variant). Minimum Platforms (2025) is also interval-sweep. — [217646](https://leetcode.com/discuss/post/217646/cisco-meraki-phone-interview-swe-internship/); [347384](https://leetcode.com/discuss/post/347384/cisco-meraki-full-stack-se-sfo-june-2019-reject/); [5267869](https://leetcode.com/discuss/interview-experience/5267869/Interview-Experience-at-Cisco-Meraki(SWE-Intern)-(Cisco)/)
- **DP:** House Robber (2024 OA); Cherry Pickup-like (2023); Burst Balloons-like (2022); max-coins variant (2024 OA); campus OA DP (2024). — [6066363](https://leetcode.com/discuss/interview-experience/6066363/); [4264700](https://leetcode.com/discuss/post/4264700/Cisco-or-SWE-(Intern-+-FTE)-or-Banglore-Offer/); [2920350](https://leetcode.com/discuss/interview-experience/2920350/Cisco-or-Software-Engineer-New-Grad-or-Bengaluru-or-Nov-2022-OFFER/); [5908835](https://leetcode.com/discuss/interview-question/5908835/Cisco-or-SDE-2-or-OA-or-2-yr-exp/)
- **Stack:** Next Greater Element (2025). — [7007627](https://leetcode.com/discuss/interview-experience/7007627)
- **Trees, graphs and tries:**
  - Zigzag Level Order (2020, asked twice);
  - Minimum Knight Moves, a BFS problem (2020);
  - Floyd–Warshall (2023);
  - graph BFS in the OA (2024);
  - dictionary/trie design (2023).
  — [938848](https://leetcode.com/discuss/interview-experience/938848/cisco-software-engineer-3-bangalore-nov-2020-offer); [4411641](https://leetcode.com/discuss/interview-experience/4411641/); [6146267](https://leetcode.com/discuss/post/6146267/); [4264700](https://leetcode.com/discuss/post/4264700/Cisco-or-SWE-(Intern-+-FTE)-or-Banglore-Offer/)
- **Bit manipulation:** a medium bit problem (2022 new grad); a bit-manipulation problem (2023 intern); a bitmask DP problem (OA snippet). — [2920350](https://leetcode.com/discuss/interview-experience/2920350/Cisco-or-Software-Engineer-New-Grad-or-Bengaluru-or-Nov-2022-OFFER/); [4411641](https://leetcode.com/discuss/interview-experience/4411641/)
- **Hard classics (US senior, ~2019):** Median of Two Sorted Arrays and Merge k Sorted Lists. — [297403](https://leetcode.com/discuss/post/297403/cisco-senior-software-engineer-backend/)
- **Design and concurrency:**
  - API rate limiter LLD (2022);
  - vending machine (2021);
  - Java multithreading (2020);
  - Fibonacci via Go channels (2025);
  - Netflix system design (2023);
  - chat/helping system design (2026).
  — [1689868](https://leetcode.com/discuss/interview-experience/1689868/cisco-software-engineer-ii-g6-bangalore-jan-2022-offer/); [1645339](https://leetcode.com/discuss/post/1645339/cisco-software-engineer-bangalore-december-2021-accept/); [6323099](https://leetcode.com/discuss/interview-experience/6323099/); [7526450](https://leetcode.com/discuss/post/7526450/cisco-fy26-winter-intern-fte-detailed-in-n0hu/)
- **Networking-flavoured items:**
  - IPv4 validation in an OA (snippet), mapping to LC 468 Validate IP Address (Medium) (inferred);
  - TCP/UDP, ping, OSI, ports, the three-way handshake, routers vs switches, subnetting;
  - a VLAN-tagging debugging task (Meraki SF, Glassdoor-sourced snippet).
  — [4282163](https://leetcode.com/discuss/interview-experience/4282163/); [4411641](https://leetcode.com/discuss/interview-experience/4411641/); [5267869](https://leetcode.com/discuss/interview-experience/5267869/Interview-Experience-at-Cisco-Meraki(SWE-Intern)-(Cisco)/); [1645339](https://leetcode.com/discuss/post/1645339/cisco-software-engineer-bangalore-december-2021-accept/)

### Inferences
- Merge Intervals (LC 56) is the single most repeated named problem, mainly from Meraki. Maximum Subarray (LC 53) and linked-list reversal (LC 206/92) are the most repeated for core Cisco.
- Networking-flavoured *coding* (IP validation) is reported far less often than networking *theory*. Networking knowledge is a larger differentiator than unusual DSA.

### Gaps
- There is no reliable frequency count; the sample is about 35 posts, many with only partial contents visible.
- Aggregator "most asked Cisco problems" lists (Talentd, dsaprep, hynts) were not used as evidence because they are not first-hand reports.
