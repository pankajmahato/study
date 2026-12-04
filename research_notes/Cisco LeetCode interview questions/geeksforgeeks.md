# Cisco Coding Interview Questions Reported on GeeksforGeeks (newest first, mapped to LeetCode)

Method note: GfG shows only a "Last Updated" date, not the original publication date. Many Cisco articles share the same bulk-edit date, 23 Jul 2025, so that date says nothing about when the interview happened. Entries are therefore ordered by **interview date where the article states one**, then by last-updated date. Every LeetCode (LC) mapping below is my own inference unless the article itself names the LC problem. Only 2 articles name LC problems directly ("Two Sum" and "similar to Jump Game 1"). Sources: GfG Cisco tag pages 1–3 ([p1](https://www.geeksforgeeks.org/tag/cisco/), [p2](https://www.geeksforgeeks.org/tag/cisco/page/2/?type=recent), [p3](https://www.geeksforgeeks.org/tag/cisco/page/3/?type=recent)). The tag holds about 214 posts across 15 pages, and many of them are not interview experiences.

## What coding problems are reported in GfG Cisco interview experiences (2026 → older)?

### Takeaway
GfG reports are dominated by intern and new-grad (India, mostly Bengaluru) experiences. The coding asked in interviews is mostly Easy/Medium classics: LRU Cache, linked-list basics (cycle, middle, intersection), Two Sum, Single Number, Longest Substring Without Repeating Characters, 3Sum, and Snakes and Ladders. OA problems are usually reported only as topics (DP + Graph is the most common pair). The only 2026 GfG article (Cyber Security Engineer) reports no coding at all.

### Cited Findings

**2026**
1. **Cyber Security Engineer (fresher), Bengaluru.** Interview 10 Sep 2026; article updated 15 Sep 2026. Rounds: screening, technical (OSI/TCP-IP, TCP vs UDP, subnetting, DNS, HTTP/HTTPS, firewalls, VPNs), managerial/HR. **No OA and no coding problems reported.** — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-cyber-security-engineer-interview-experience-2026/)

**2025**
2. **Software Engineering Internship 2025, OA across Indian colleges.** Article updated 25 Sep 2025; interview date not stated (OA was about 20–30 days before the interviews).
   - OA: 40 MCQs (aptitude, CN, OS) + 2 coding. One coding problem was "mainly about a Trie" (statement not given, so vague). Possible LC 208 Implement Trie (Medium), inference only.
   - Tech R1: **LRU cache**, coded with a doubly linked list + hash set/map. Maps to **LC 146 LRU Cache (Medium)** (inference, strong match).
   - Managerial R2: OS/file systems/networking theory, no coding. HR R3. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-internship-2025/)
3. **Cisco Women Internship Program (CWIP), 2nd-year summer intern, on-campus.** Tech R1 19 Feb 2025, Managerial R2 20 Feb 2025. Article updated 8 Sep 2025. The OA is dated "10 Feb 2024" in the article, probably a typo for 2025.
   - OA (90 min): 45 MCQs (CN, OOP, OS, DBMS, aptitude, fundamentals) + 2 DSA, one linked-list problem and one sorting problem (vague).
   - Tech R1: swap two numbers without a third variable (no LC equivalent). A **Subset Sum variant that also returns the count of subsets** maps loosely to LC 416 Partition Equal Subset Sum (Medium) or LC 494 Target Sum (Medium); the closest exact match is GfG "Perfect Sum" (inference). Also the Burning Candles puzzle.
   - Managerial R2: **detect a loop in a linked list**, maps to **LC 141 Linked List Cycle (Easy)** (inference). **Sudoku solver (approach only)**, maps to **LC 37 Sudoku Solver (Hard)** (inference). Also the 3 bulbs/3 switches puzzle, SQL, OSI, Java/OOP. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-women-internship-program-cwip-on-campus-2025-2nd-year-summer-internship/)
4. **On-campus internship (college not named).** Article updated 26 Jul 2025; date not stated.
   - OA: 40 MCQs (aptitude, CN, OS, DB, algorithms) + 2 coding, one Graph and one DP (statements not given, vague). 11 of about 500 students were shortlisted.
   - Tech R1: projects and OS scheduling algorithms, no coding reported. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-on-campus-internship/)

**2024**
5. **Summer Internship 2025, off-campus (referral), selected.** OA 2 Sep 2024; Tech R1 14 Oct 2024; HM R2 22 Oct 2024; ETR 28 Oct 2024. GfG has two near-identical articles, updated 7 Nov 2024 and 23 Jul 2025.
   - OA: 42 MCQs (CN, OOP, OS, DBMS, aptitude, fundamentals) + 2 DSA, one DP and one Graph (vague).
   - Tech R1 (Software Engineer interviewer, 45 min): "something similar to" **Frequency of Characters in Alphabetical Order** (a GfG problem). There is no exact LC match; the nearest is LC 451 Sort Characters By Frequency (Medium) (weak inference).
   - HM R2: choose a data structure for an Employee Database and give complexities; system design "Instagram competitor"; delay handling in distributed systems. — [GfG A](https://www.geeksforgeeks.org/interview-experiences/cisco-summer-internship-interview-experience-off-campus-2025-summer-1/); [GfG B](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-off-campus-2025-summer-internship/)
6. **Software Engineer Intern (Network/Embedded/App Dev), India UHR, not selected.** HackerRank OA 2 Sep 2024 (the same OA date as #5); Tech interview 27 Sep (2024 implied). Article updated 30 Sep 2024.
   - OA: about 40 MCQs (computer fundamentals, electronic communication, aptitude) + 2 coding rated "Leetcode medium-hard" (statements not given).
   - Tech: an easy-to-medium **"number of denominations"** problem (full statement not given). Probably LC 322 Coin Change (Medium) or LC 518 Coin Change II (Medium) (inference, uncertain). Also OOP, memory management, gateways, TCP/IP, DHCP, SSH. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-india-interview-experience-software-engineer-intern24/)
7. **Software Engineer, on-campus 2024 (CSE), not selected.** Article updated 10 Oct 2024; date not stated.
   - OA: coding + aptitude (no details).
   - Tech: "check if 2 strings are same or not using bitwise operators only" (XOR trick, no LC equivalent). Also IP address classes, OSI vs TCP/IP, router/hub/switch, DNS vs DHCP. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-on-campus-2024/)
8. **SWE Internship (Network/Embedded/App Dev), India UHR, via Code with Cisco, selected.** Article updated 29 Sep 2024; date not clearly stated (a screenshot filename suggests a shortlist email around May 2024).
   - OA (90 min): 10 MCQs (aptitude, CN, OS) + 2 coding rated "LeetCode Easy to Medium" (not named). C++ was not offered.
   - Tech: **implement a BST** (or a doubly linked list), maps loosely to LC 701 Insert into a BST (Medium) or LC 707 Design Linked List (Medium) (inference). **Optimized bubble sort** (no LC). Also processes/threads, deadlock, scheduling, OSI, TCP vs UDP.
   - Managerial: projects (S3), OS/CN, no DSA. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-internship-2024/)
9. **Network/Embedded/Application Development, off-campus, not selected.** Article updated 11 Sep 2024; date not stated.
   - Tech R1 (60 min): "write a program to find the number of objects created by a class, at any point of time" (OOP static counter, no LC). Also static functions vs static variables, BST concept and use case, C++ includes, "what happens when you type www.google.com", TCP vs UDP, orphan processes, and designing a custom password-hashing function. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-network-embedded-application-development-off-campus/)
10. **"Candidate Evaluation Rounds" (role and date not stated).** Article updated 14 May 2024. 50-MCQ written test (math, logic, computer basics); REST API design; REST vs SOAP; SQL vs NoSQL; **JavaScript form-validation** coding task (vague, no LC). — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-candidate-evaluation-rounds/)

**2023**
11. **SDE Summer Intern 2024 (Webex, college not named).** Tech R1 27 Sep 2023; Managerial R2 29 Sep 2023; result 11 Oct 2023. Article updated 1 Oct 2024.
    - Cisco Ideathon 2023 team OA: 3 coding problems at about LC Medium, one "pretty similar to Jump Game 1", maps to **LC 55 Jump Game (Medium)** (named by the author).
    - Second OA: OS/CN/OOP objective questions + 2 coding at about "LeetCode hard" (not named).
    - Tech R1: **"It was 2sum on Leetcode"**, i.e. **LC 1 Two Sum (Easy)** (named by the author). Also a web-crawling design-on-the-spot question that the candidate related to graphs (loosely LC 1236 Web Crawler, Medium, premium; inference). CN, OS, aptitude, guesstimates. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-sde-summer-intern-2024/)
12. **Software Engineering Summer Internship 2023, off-campus, not selected.** Code with Cisco 28 Jun 2023; OA 4 Sep 2023; Tech 27 Sep 2023; Managerial 29 Sep 2023. Article updated 23 Jul 2025.
    - Code with Cisco (1 hr, team): Q1 greedy (easy-medium), Q2 3D DP (medium-hard), Q3 DP (hard). All vague.
    - OA (90 min): 40 easy MCQs (networking, OS) + 2 medium coding (not named). Languages offered were C, Python and Java, not C++.
    - Tech: **find the element that appears once when all others appear twice**, maps to **LC 136 Single Number (Easy)** (inference, strong match). **Second largest element in a BST** has no exact LC; the nearest is LC 230 Kth Smallest Element in a BST (Medium) via reverse inorder (inference). OS: paging, segmentation, thrashing. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-summer-internship-off-campus-2023/)
13. **New grad (Tier-3 B.Tech CSE), Code with Cisco G4 2023, 6-month intern + FTE, Bengaluru, selected.** OA 28 Jun 2023; onsite hackathon 13–14 Jul 2023; rounds 1 Sep 2023. Article updated 28 May 2024.
    - OA (team, 1 hr): P1 "similar to Codeforces 1132F" (Clear the String, interval DP), which matches **LC 664 Strange Printer (Hard)** (inference, same problem). P2 "similar to CSES 1097" (Removal Game), which matches **LC 486 Predict the Winner (Medium)** / LC 877 Stone Game (inference). P3 "a simple Greedy" (vague).
    - Hackathon: graph visualisation tool, a cyber-security game, dynamic graph connectivity.
    - Exec R3: **intersection of two linked lists**, maps to **LC 160 Intersection of Two Linked Lists (Easy)** (inference). "Sorting in O(n)" answered with a BST inorder traversal (no LC). Tech R1 had no coding (C pointers, memory, OS booting, IP vs MAC, stack/queue). — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-g4-code-with-cisco-2023/)
14. **SDE for Cloud Applications, 6-month intern + FTE, on-campus, Cisco Bengaluru.** Cisco visited in the "last week of August" (year not stated, likely 2023). Article updated 13 Jan 2024.
    - HackerRank OA (60 min): 41 MCQs (networking, OS, mental ability "Very Important", computer architecture) + 1 "medium graph problem" where simple BFS was enough (vague).
    - R1 (VS Code pair programming): "a string question, in which I had to use queue and a hashmap" (statement not given; possibly LC 387 First Unique Character in a String, Easy, or GfG "first non-repeating character in a stream", which is speculative). OOP/polymorphism.
    - R2: Terraform/AWS project, MongoDB sharding. 4 of 25 selected. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-for-cloud-applications-6-month-internship-fte-on-campus/)

**Undated or older**
15. **Software Engineer (IT profile, Supply Chain), on-campus, Bangalore relocation, January internship + FTE, selected.** Article updated 24 Jun 2025; interview date not stated (likely older, given the bulk-edit pattern).
    - HackerRank OA (70 min): 15 MCQs (electronics, CN, aptitude, DS). Coding Q1 **longest substring without repeating characters**, maps to **LC 3 (Medium)** (inference, exact). Coding Q2: parenthesize an expression of +, -, * to maximize its value, described as a matrix-chain-multiplication variant; related to LC 241 Different Ways to Add Parentheses (Medium) (inference, not exact).
    - Tech (panel): **middle node of a linked list**, maps to **LC 876 Middle of the Linked List (Easy)** (inference). **Array of 1..1000, find the two missing numbers** has no exact LC; it extends LC 268 Missing Number (Easy) and is CTCI "Missing Two" (inference). Also Binary Tree vs Trie, a puzzle (88888888 summed with + to make 1000), and SQL queries. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineer-2/)
16. **Software Engineer II (2–5 yrs experienced hire).** Process took about 1 month; date not stated. Article updated 23 Jul 2025.
    - HackerRank OA: **5 coding problems in 90 min** (not described).
    - Tech I: one sorting problem (vague), plus Git, Docker, Kubernetes, Python.
    - Tech II: **sort a binary string** ("0010101001101" → all 0s then 1s), analogous to LC 75 Sort Colors (Medium) / LC 905 Sort Array By Parity (Easy) (inference). **Find a triplet that sums to a given value**, maps to **LC 15 3Sum (Medium)** / LC 16 3Sum Closest (inference); approach only.
    - Managerial: scaling, stateful apps, virtual memory, Linux. — [GfG](https://www.geeksforgeeks.org/?p=566128)
17. **Software Engineer (Network/Embedded/Application Developer), on-campus 2021, virtual (COVID), selected.** Article updated 15 Jul 2025.
    - HackerRank OA (1 hr): coding **"Snake and Ladder"**, maps to **LC 909 Snakes and Ladders (Medium)** (inference; the GfG classic is the BFS minimum-dice-throws version). MCQs on aptitude (P&C, calendar), reasoning, code output, networking, OS, and 1–2 ML questions.
    - Tech R2: cybersecurity, ping/tracert, Nmap/Wireshark, what happens when a URL is typed. No coding.
    - Managerial R3: **Fibonacci series**, maps to **LC 509 Fibonacci Number (Easy)**. **Insert a node in a linked list**, maps to LC 707 Design Linked List (Medium) (inference). — [GfG](https://www.geeksforgeeks.org/?p=495390)
18. **SDE-1 (2019–20 placement season, per the author's timeline).** Article updated 23 Jul 2025.
    - Tech R2: a game problem similar to GfG "Optimal Strategy for a Game", maps to **LC 486 Predict the Winner (Medium)** / LC 877 Stone Game (inference); asked to optimize. A problem similar to "aggressive cows", maps to **LC 1552 Magnetic Force Between Two Balls (Medium)** (inference, equivalent binary search on the answer).
    - Tech R1: OS/OOP/CN with no coding (the interviewer said the OA already covered coding). R4: a probability question + a puzzle. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-1/)

### Inferences
- The highest-confidence LC mappings (article statement nearly identical to the LC problem) are LC 1, 3, 136, 141, 146, 160, 876, 909, and 509. LC 55 is "pretty similar" in the author's words. All other mappings are approximate.
- Two separate candidates (#5 and #6) took the OA on **2 Sep 2024**. This suggests one national Cisco HackerRank OA for 2025 summer interns (UHR India). Neither published the problems; one said they were DP + Graph.
- The Code with Cisco 2023 OA problems (CF 1132F and CSES 1097) are interval/game DP, harder than the interview-round problems.

### Gaps
- Not fetched for lack of budget: tag page 3 articles (Ideathon 2023 ×4, Graduate Apprentice 2023, Technical Apprentice 2022, On-Campus 2023, Internship On-Campus 2023-24, Summer Intern Off-campus, "Cisco Interview Experience for SWE", "CISCO Interview Experience" (-4), TCE Trainee), tag pages 4–15, and the Ideathon 2024 / Consulting Engineer articles on page 1. They may contain more problems. URLs are listed in [tag p3](https://www.geeksforgeeks.org/tag/cisco/page/3/?type=recent) and [tag p1](https://www.geeksforgeeks.org/tag/cisco/).
- GfG "Cisco Interview Preparation", "Cisco Topics for Interview Preparation" and "Cisco Interview Questions and Answers for Technical Profiles" pages were not fetched. These are editorial compilations, not first-hand reports.
- No 2026 GfG article reports a coding problem. No 2025–2026 experienced-hire (non-intern) SWE coding reports were found on GfG.
- Original publication dates are unavailable; GfG shows only last-updated dates.

## What is in the Cisco online assessment (MCQs + coding) vs technical rounds?

### Takeaway
The Cisco campus/intern OA is very consistent: a HackerRank test of about 40–45 MCQs (CN, OS, aptitude, plus OOP/DBMS/fundamentals and sometimes electronics) + 2 coding problems (usually DP and/or Graph, rated Medium to Medium-Hard), in 60–90 min. Technical rounds are lighter on coding (one Easy/Medium problem, often linked list or array) and heavy on CN/OS/OOP and resume projects. Managerial rounds sometimes add an approach-only DSA question or a puzzle.

### Cited Findings
- 2025 SWE intern OA: 40 MCQs (aptitude, CN, OS equally) + 2 coding (one Trie). — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-internship-2025/)
- CWIP 2025 OA: 90 min, 45 MCQs (CN, OOP, OS, DBMS, aptitude, fundamentals) + 2 DSA (linked list, sorting). — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-women-internship-program-cwip-on-campus-2025-2nd-year-summer-internship/)
- On-campus intern OA: 40 MCQs + 2 coding (Graph, DP); 11 of about 500 shortlisted. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-on-campus-internship/)
- 2 Sep 2024 OA: 42 MCQs + DP + Graph. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-summer-internship-interview-experience-off-campus-2025-summer-1/). Another candidate on the same date: about 40 MCQs including electronic communication, 2 coding rated "Leetcode medium-hard". — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-india-interview-experience-software-engineer-intern24/)
- 2023 OA: 90 min, 40 easy MCQs (networking, OS) + 2 medium coding; languages C, Python and Java only, no C++. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-summer-internship-off-campus-2023/). C++ was also unavailable in a 2024 OA. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-internship-2024/)
- Cloud Apps OA: 60 min, 41 MCQs (networking, OS, mental ability, computer architecture) + 1 BFS graph problem. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-for-cloud-applications-6-month-internship-fte-on-campus/)
- Experienced hire (SWE II): OA was 5 coding problems in 90 min, with no MCQs reported. — [GfG](https://www.geeksforgeeks.org/?p=566128)
- Code with Cisco / Ideathon are separate team coding contests (3 problems, 1–1.5 hr) that act as a pre-filter to a second OA. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-g4-code-with-cisco-2023/); [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-sde-summer-intern-2024/)
- One author called CN "a mandatory topic for Cisco applicants". — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-internship-2024/)
- Typical flow: OA → Technical (45–60 min) → Managerial/HM → "ETR connect" HR call (10–15 min: stipend, relocation to Bengaluru, availability). — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-off-campus-2025-summer-internship/)
- Some candidates got no coding in technical rounds; one interviewer said coding was "already checked" in the OA. — [GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-1/)

### Inferences
- OA coding is harder (Medium-Hard DP/Graph) than interview coding (Easy/Medium). Interview coding frequently has a systems flavor (LRU cache, bitwise tricks, OOP object counter).

### Gaps
- No OA problem statements from 2024–2026 are published on GfG. Authors consistently withhold them; one links to an unverified external LeetCode discuss thread.

## Which problems/topics recur most?

### Takeaway
Linked lists are the most frequent interview coding topic (cycle, middle, intersection, insertion, plus an OA linked-list problem), followed by BST questions and DP/Graph in OAs. Non-coding: CN (OSI vs TCP/IP, TCP vs UDP, subnetting, DNS/DHCP, "type google.com") and OS (scheduling, processes/threads, deadlock, memory) appear in nearly every report.

### Cited Findings
- Linked list: loop detection ([CWIP](https://www.geeksforgeeks.org/interview-experiences/cisco-women-internship-program-cwip-on-campus-2025-2nd-year-summer-internship/)), middle node ([SE](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineer-2/)), intersection ([G4 2023](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-g4-code-with-cisco-2023/)), insertion ([2021](https://www.geeksforgeeks.org/?p=495390)), LRU via a DLL ([2025](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-internship-2025/)), and implementing a DLL or BST ([2024](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-internship-2024/)).
- BST: implement a BST ([2024](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-internship-2024/)), second largest in a BST ([2023](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-summer-internship-off-campus-2023/)), BST concept/use case ([off-campus](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-network-embedded-application-development-off-campus/)), O(n) sort via BST inorder ([G4](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-g4-code-with-cisco-2023/)).
- DP + Graph in OAs: [on-campus intern](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-on-campus-internship/), [off-campus 2025 summer](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-off-campus-2025-summer-internship/), [Cloud Apps BFS](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-for-cloud-applications-6-month-internship-fte-on-campus/), and the Code with Cisco DP problems ([2023](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-summer-internship-off-campus-2023/)).
- Game DP (Optimal Strategy / Removal Game) appears twice: [SDE-1](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-1/) and [G4 2023 OA (CSES 1097)](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-g4-code-with-cisco-2023/).
- Trie appears twice: 2025 OA ([GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineering-internship-2025/)) and Binary Tree vs Trie ([GfG](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineer-2/)).
- Puzzles recur in managerial rounds: burning candles, 3 bulbs/3 switches ([CWIP](https://www.geeksforgeeks.org/interview-experiences/cisco-women-internship-program-cwip-on-campus-2025-2nd-year-summer-internship/)), 88888888 → 1000 ([SE](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-software-engineer-2/)), and probability/puzzle ([SDE-1](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-sde-1/)).
- "What happens when you type a URL" appears twice: [2021](https://www.geeksforgeeks.org/?p=495390) and [off-campus](https://www.geeksforgeeks.org/interview-experiences/cisco-interview-experience-for-network-embedded-application-development-off-campus/).

### Inferences
- Suggested LC practice set derived from these reports: LC 146, 141/142, 876, 160, 707, 136, 1, 3, 15, 55, 75, 909, 486/877, 1552, 322/518, 208, 230, 37, 241, 664, plus bit-manipulation basics.
- The sample is mostly Indian intern/new-grad reports. It is not representative of US or experienced-hire loops.

### Gaps
- Frequency counts are based on 18 fetched reports out of roughly 40–60 Cisco interview experiences on GfG; unfetched pages may change the ranking.
