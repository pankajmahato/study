//package com.shivam151990.random;
//
//import org.junit.Test;
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertTrue;
//import static org.junit.Assert.fail;
//
//import java.time.Duration;
//import java.time.Instant;
//import java.util.*;
//import java.util.concurrent.CountDownLatch;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//import java.util.concurrent.TimeUnit;
//import java.util.concurrent.atomic.AtomicBoolean;
//import java.util.stream.Collectors;
//
//public class TestJunit {
//    // Common config
//    private static final Duration WINDOW = Duration.ofMinutes(5);
//    private static final Duration ALLOWED_LATENESS = Duration.ofSeconds(30);
//    private static final int CAP = 10;
//    private static final int N = 3;
//
//    private static EventStore<Long, Integer> newStore() {
//        return new WindowedEventStore<>(N, WINDOW, ALLOWED_LATENESS, CAP, Integer::compareTo);
//    }
//
//    private static Event<Long, Integer> ev(String id, long publisher, int value) {
//        return new Event<>(id, publisher, value);
//    }
//
//    // ---- Tests ----
//
//    @Test
//    public void inOrder_basicTopN() {
//        EventStore<Long, Integer> store = newStore();
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//
//        store.onEvent(ev("e1", 42L, 5),  t0.plusSeconds(0));
//        store.onEvent(ev("e2", 42L, 7),  t0.plusSeconds(10));
//        store.onEvent(ev("e3", 42L, 6),  t0.plusSeconds(20));
//
//        List<Integer> out = store.query(42L, t0.plusSeconds(20));
//        assertEquals(List.of(7, 6, 5), out);
//    }
//
//    @Test
//    public void outOfOrder_withinPerPublisherAllowedLateness_isAccepted() {
//        EventStore<Long, Integer> store = newStore();
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//
//        // Establish maxSeen for publisher 7
//        store.onEvent(ev("a", 7L, 10), t0.plusSeconds(30)); // maxSeen=+30, allowedLateness=30 → WM=0
//        // Out-of-order but >= WM → accepted
//        store.onEvent(ev("b", 7L, 12), t0.plusSeconds(5));
//
//        List<Integer> out = store.query(7L, t0.plusSeconds(31));
//        assertEquals(List.of(12, 10), out);
//    }
//
//    @Test
//    public void tooLate_relativeToPerPublisherAllowedLateness_isDropped() {
//        EventStore<Long, Integer> store = newStore();
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//
//        // Advance maxSeen to 100s → WM = 70s
//        store.onEvent(ev("a", 9L, 1), t0.plusSeconds(100));
//        // This is older than WM (=70s) → dropped
//        store.onEvent(ev("late", 9L, 999), t0.plusSeconds(60));
//
//        List<Integer> out = store.query(9L, t0.plusSeconds(101));
//        assertEquals(List.of(1), out);
//    }
//
//    @Test
//    public void dedup_byEventId_isIgnored() {
//        EventStore<Long, Integer> store = newStore();
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//
//        store.onEvent(ev("dup", 111L, 50), t0.plusSeconds(5));
//        store.onEvent(ev("dup", 111L, 999), t0.plusSeconds(6)); // same id → ignored
//
//        assertEquals(List.of(50), store.query(111L, t0.plusSeconds(10)));
//    }
//
//    @Test
//    public void capacity_eviction_dropsLeastImpactful_smallest() {
//        // Use small cap to force eviction
//        EventStore<Long, Integer> store = new WindowedEventStore<>(N, WINDOW, ALLOWED_LATENESS, 4, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//        long p = 77L;
//
//        store.onEvent(ev("a", p, 5),  t0.plusSeconds(10));
//        store.onEvent(ev("b", p, 7),  t0.plusSeconds(11));
//        store.onEvent(ev("c", p, 12), t0.plusSeconds(12));
//        store.onEvent(ev("d", p, 6),  t0.plusSeconds(13)); // cap reached
//        // Next insert triggers eviction of least impactful (smallest value=5)
//        store.onEvent(ev("e", p, 9),  t0.plusSeconds(14));
//
//        assertEquals(List.of(12, 9, 7), store.query(p, t0.plusSeconds(15)));
//    }
//
//    @Test
//    public void capacity_eviction_tieOnSmallest_evictsOldest() {
//        EventStore<Long, Integer> store = new WindowedEventStore<>(
//                N, Duration.ofSeconds(20), ALLOWED_LATENESS, 3, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//        long p = 123L;
//
//        // Two equal smallest values at different times
//        store.onEvent(ev("a-old5", p, 5),  t0.plusSeconds(0));  // older 5
//        store.onEvent(ev("b-new5", p, 5),  t0.plusSeconds(5));  // newer 5
//        // A larger value
//        store.onEvent(ev("c-10",   p, 10), t0.plusSeconds(10)); // cap reached (3)
//
//        // Exceed CAP -> must evict one of the tied-smallest (the 5s).
//        // Correct behavior: evict OLDEST (the 5 at t=0), keep newer 5 at t=5.
//        store.onEvent(ev("d-7",    p, 7),  t0.plusSeconds(6));  // triggers eviction
//
//        // Choose 'now' so that window=[now-20s, now] includes t=5,6,10 but EXCLUDES t=0.
//        Instant now = t0.plusSeconds(25); // windowStart = t0+5s
//
//        // If oldest 5 (t=0) was evicted (correct), 5 @ t=5 remains → expect [10,7,5].
//        // If the newer 5 (t=5) was incorrectly evicted, remaining 5 is at t=0 (outside window) → we'd see [10,7] only.
//        List<Integer> out = store.query(p, now);
//        assertEquals(List.of(10, 7, 5), out);
//    }
//
//    @Test
//    public void capacity_eviction_mayDiscardIncoming_ifItIsLeastImpactful() {
//        EventStore<Long, Integer> store = new WindowedEventStore<>(4, WINDOW, ALLOWED_LATENESS, 4, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//        long p = 88L;
//
//        store.onEvent(ev("a", p, 10), t0.plusSeconds(1));
//        store.onEvent(ev("b", p, 9),  t0.plusSeconds(2));
//        store.onEvent(ev("c", p, 8),  t0.plusSeconds(3));
//        store.onEvent(ev("d", p, 7),  t0.plusSeconds(4)); // cap reached
//
//        // Incoming is value=1 (smallest) → it should be evicted; state unchanged
//        store.onEvent(ev("e", p, 1),  t0.plusSeconds(5));
//
//        assertEquals(List.of(10, 9, 8, 7), store.query(p, t0.plusSeconds(6)));
//    }
//
//    @Test
//    public void window_boundary_inclusion() {
//        EventStore<Long, Integer> store = newStore();
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//        long p = 66L;
//
//        // Event exactly at now - window.
//        store.onEvent(ev("edge-1", p, 999), t0.minusSeconds(WINDOW.toSeconds()));
//
//        // Event at now.
//        store.onEvent(ev("edge-2", p, 100), t0);
//
//        List<Integer> out = store.query(p, t0);
//        assertEquals(List.of(999, 100), out);
//    }
//
//    @Test
//    public void oldOutOfWindow_pruning() {
//        EventStore<Long, Integer> store = newStore();
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//        long p = 66L;
//
//        // Event at now - window - 10.
//        store.onEvent(ev("old", p, 999), t0.minusSeconds(WINDOW.toSeconds()).minusSeconds(10));
//
//        // Event at now. Should prune the old event which is out of window now.
//        store.onEvent(ev("new", p, 100), t0);
//
//        List<Integer> out = store.query(p, t0.plusSeconds(10));
//        assertEquals(List.of(100), out);
//    }
//
//    @Test
//    public void perPublisher_isolation_of_allowedLateness_and_windows() {
//        EventStore<Long, Integer> store = newStore();
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//
//        // Latest event for Publisher A (id=1) is now.
//        store.onEvent(ev("a1", 1L, 101), t0);
//        // This event which is out of allowed lateness for publisher A not allowed.
//        store.onEvent(ev("a2", 1L, 100), t0.minusSeconds(40));
//        // Latest event for Publisher B (id=2) is now - 5s.
//        store.onEvent(ev("b1", 2L, 201), t0.minusSeconds(5));
//        // This even which is within allowed lateness for publisher B allowed.
//        store.onEvent(ev("b2", 2L, 200), t0.minusSeconds(30));
//
//
//        assertEquals(List.of(101), store.query(1L, t0));
//        assertEquals(List.of(201, 200), store.query(2L, t0));
//    }
//
//    @Test
//    public void nGreaterThanAvailable_returnsAll() {
//        EventStore<Long, Integer> store =
//                new WindowedEventStore<>(5, WINDOW, ALLOWED_LATENESS, CAP, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T10:00:00Z");
//
//        store.onEvent(ev("a", 999L, 3), t0.plusSeconds(1));
//        store.onEvent(ev("b", 999L, 2), t0.plusSeconds(2));
//
//        assertEquals(List.of(3, 2), store.query(999L, t0.plusSeconds(3)));
//    }
//
//    @Test
//    public void allowedLateness_boundary_exactlyAtAndBelow() {
//        EventStore<Long, Integer> store = new WindowedEventStore<>(3, WINDOW, ALLOWED_LATENESS, 10, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//        long p = 1L;
//        store.onEvent(ev("m", p, 1), t0.plusSeconds(40));
//        store.onEvent(ev("edge", p, 100), t0.plusSeconds(10));
//        // dropped
//        store.onEvent(ev("below", p, 200), t0.plusSeconds(9));
//
//        assertEquals(List.of(100, 1), store.query(p, t0.plusSeconds(41)));
//    }
//
//    @Test
//    public void capEqualsOne_variants() {
//        EventStore<Long, Integer> store = new WindowedEventStore<>(1, WINDOW, ALLOWED_LATENESS, 1, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//        long p = 2L;
//
//        store.onEvent(ev("a", p, 5), t0.plusSeconds(1)); // keep 5
//        store.onEvent(ev("b", p, 3), t0.plusSeconds(2)); // incoming 3 is smallest → evicted
//        store.onEvent(ev("c", p, 9), t0.plusSeconds(3)); // evict 5, keep 9
//
//        assertEquals(List.of(9), store.query(p, t0.plusSeconds(4)));
//    }
//
//    @Test
//    public void eviction_tiebreak_valueEqual_oldestEvicted_thenIdOrder() {
//        EventStore<Long, Integer> store = new WindowedEventStore<>(N, Duration.ofSeconds(5), Duration.ZERO, 2, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//        long p = 3L;
//
//        // 1) Two equal events at same time
//        store.onEvent(ev("b",  p, 10), t0.plusSeconds(6));    // in-window later
//        store.onEvent(ev("aa", p, 10), t0.plusSeconds(6));    // in-window later
//        // After inserting "aa", cap=2 should drop the oldest (the "old" @ t=0)
//
//        // 3) Add a third equal event at same time to force ID tie-break eviction
//        store.onEvent(ev("ab", p, 10), t0.plusSeconds(6));    // triggers eviction among {"b","aa","ab"} at same time/value
//        // Correct behavior: evict "aa" (smallest ID), keep {"ab","b"}
//
//        // 4) Re-insert "aa" with higher value; accepted only if previous "aa" was evicted
//        store.onEvent(ev("aa", p, 11), t0.plusSeconds(7));    // should be accepted if "aa" was evicted
//
//        // Query so that window = [t0+5, t0+10]; excludes t0+0 (old), includes t0+6 and t0+7
//        Instant now = t0.plusSeconds(10);
//
//        // Expect Top-N = [11,10] (11 from new "aa", 10 from either "ab" or "b").
//        // If tie-break eviction failed (didn't evict "aa"), the new "aa" would be deduped and 11 would not appear.
//        List<Integer> out = store.query(p, now);
//        assertEquals(List.of(11, 10), out);
//    }
//
//    @Test
//    public void dedup_scopedPerPublisher_sameIdDoesNotCrossPublishers() {
//        EventStore<Long, Integer> store = new WindowedEventStore<>(3, WINDOW, ALLOWED_LATENESS, 10, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//
//        // Same eventId on different publishers → both should be kept (dedup scoped per publisher)
//        store.onEvent(ev("same", 10L, 5), t0.plusSeconds(1));
//        store.onEvent(ev("same", 11L, 7), t0.plusSeconds(1));
//
//        assertEquals(List.of(5), store.query(10L, t0.plusSeconds(2)));
//        assertEquals(List.of(7), store.query(11L, t0.plusSeconds(2)));
//    }
//
//    @Test
//    public void allowedLateness_zero_onlyNonLateAccepted() {
//        EventStore<Long, Integer> store = new WindowedEventStore<>(3, WINDOW, Duration.ZERO, 10, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//        long p = 4L;
//
//        store.onEvent(ev("a", p, 1),  t0.plusSeconds(10));           // maxSeen=10
//        store.onEvent(ev("late", p, 999), t0.plusSeconds(9));        // < WM (==10) → drop
//        store.onEvent(ev("eq", p, 2),    t0.plusSeconds(10));        // == WM → accept
//
//        assertEquals(List.of(2, 1), store.query(p, t0.plusSeconds(11)));
//    }
//
//    @Test
//    public void query_unknownPublisher() {
//        EventStore<Long, Integer> store = new WindowedEventStore<>(3, WINDOW, ALLOWED_LATENESS, 10, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//        store.onEvent(ev("a", 1L, 1), t0);
//
//        assertTrue(store.query(2L, t0).isEmpty());
//    }
//
//    /**
//     * Multiple publishers and multiple events:
//     * Ensures Top-N is computed independently per publisher and results are descending.
//     */
//    @Test
//    public void multiplePublishers_multipleEvents_topNIsolation() {
//        EventStore<Long, Integer> store =
//                new WindowedEventStore<>(4, Duration.ofSeconds(30), ALLOWED_LATENESS, CAP, Integer::compareTo);
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//
//        long A = 101L;
//        long B = 202L;
//
//        // Publisher A events
//        store.onEvent(ev("a1", A, 5),  t0.plusSeconds(10));
//        store.onEvent(ev("a2", A, 10), t0.plusSeconds(20));
//        store.onEvent(ev("a3", A, 7),  t0.plusSeconds(30));
//        store.onEvent(ev("a4", A, 8),  t0.plusSeconds(50));
//
//        // Publisher B events
//        store.onEvent(ev("b1", B, 3),  t0.plusSeconds(12));
//        store.onEvent(ev("b2", B, 12), t0.plusSeconds(22));
//        store.onEvent(ev("b3", B, 9),  t0.plusSeconds(32));
//        store.onEvent(ev("b4", B, 15), t0.plusSeconds(52));
//
//        Instant queryNow = t0.plusSeconds(60);
//
//        assertEquals(List.of(8, 7), store.query(A, queryNow));
//        assertEquals(List.of(15, 9), store.query(B, queryNow));
//    }
//
//    /**
//     * Hot vs cold publisher:
//     * - Hot publisher advances quickly; events older than WM(hot) are dropped.
//     * - Cold publisher has lower last seen event and accepts older events that would be late for hot.
//     * Verifies allowedLateness is scoped per publisher.
//     */
//    @Test
//    public void hotPublisherDoesNotAffectColdPublisher_allowedLatenessIndependent() {
//        EventStore<Long, Integer> store = newStore();
//        Instant t0 = Instant.parse("2025-01-01T00:00:00Z");
//
//        long HOT = 1L;
//        long COLD = 2L;
//
//        // HOT publisher rapidly advances to +120s, so WM(HOT) = 90s
//        store.onEvent(ev("h1", HOT, 10), t0.plusSeconds(120));
//        // Event exactly at WM (90s) → accepted
//        store.onEvent(ev("h2", HOT, 20), t0.plusSeconds(90));
//        // Event just before WM (89s) → dropped
//        store.onEvent(ev("h3", HOT, 999), t0.plusSeconds(89));
//        // Event newer than WM (100s) → accepted
//        store.onEvent(ev("h4", HOT, 15), t0.plusSeconds(100));
//
//        // COLD publisher: its WM(COLD) is far behind, so earlier events are accepted.
//        store.onEvent(ev("c1", COLD, 7),  t0.plusSeconds(5));   // WM(COLD)=-25
//        store.onEvent(ev("c2", COLD, 11), t0.plusSeconds(4));   // 4 >= -25 → accepted (out-of-order)
//        store.onEvent(ev("c3", COLD, 8),  t0.plusSeconds(6));   // advances to 6; WM=-24
//        store.onEvent(ev("c4", COLD, 23), t0.plusSeconds(7));   // accepted
//
//        Instant queryNow = t0.plusSeconds(130);
//
//        // HOT: h1 (10 at 120s), h2 (20 at 90s), h4 (15 at 100s) kept; h3 dropped.
//        assertEquals(List.of(20, 15, 10), store.query(HOT, queryNow));
//
//        // COLD: all four accepted (none too-late for COLD), Top-3 descending.
//        assertEquals(List.of(23, 11, 8), store.query(COLD, queryNow));
//    }
//
//    @Test
//    public void topN_is_order_invariant_when_no_event_can_be_late() {
//        // Build a deterministic corpus we can shuffle with different seeds.
//        Instant base = Instant.parse("2025-01-01T00:00:00Z");
//        // 3 publishers with mixed values and staggered times (all inside big window).
//        List<Timed<Event<Long, Integer>>> corpus = new ArrayList<>();
//
//        long[] pubs = {42L, 43L, 44L};
//        int[][] vals = {
//                {5, 7, 6, 9, 12},
//                {3, 3, 8, 15, 14, 14},
//                {20, 1, 1, 2}
//        };
//
//        // Create events with unique IDs and ascending timestamps per publisher
//        for (int pIdx = 0; pIdx < pubs.length; pIdx++) {
//            long p = pubs[pIdx];
//            for (int i = 0; i < vals[pIdx].length; i++) {
//                int v = vals[pIdx][i];
//                Instant t = base.plusSeconds(10L * (pIdx + 1) + i); // staggered but all in window
//                String id = "p" + p + "-i" + i;
//                corpus.add(new Timed<>(t, ev(id, p, v)));
//            }
//        }
//
//        Duration window = Duration.ofHours(1);
//        Instant now = base.plus(window);
//        Instant windowStart = now.minus(window);
//        // Reference (expected) Top-N per publisher computed from the full set
//        Map<Long, List<Integer>> expectedTopN = Arrays.stream(pubs).boxed()
//                .collect(Collectors.toMap(
//                        p -> p,
//                        p -> computeTopNForPublisher(corpus, p, windowStart, now, N) // query at base+1h
//                ));
//
//        // Try multiple random shuffles (different seeds)
//        for (int seed = 1; seed <= 25; seed++) {
//            List<Timed<Event<Long, Integer>>> shuffled = new ArrayList<>(corpus);
//            Collections.shuffle(shuffled, new Random(seed));
//
//            EventStore<Long, Integer> store = new WindowedEventStore<>(
//                    N, window, Duration.ofHours(24), 100, Integer::compareTo);
//
//            // Ingest in shuffled order (event-time is the Timed<T>.time)
//            for (Timed<Event<Long, Integer>> te : shuffled) {
//                store.onEvent(te.value, te.time);
//            }
//
//            for (long p : pubs) {
//                List<Integer> actual = store.query(p, now);
//                assertEquals(expectedTopN.get(p), actual);
//            }
//        }
//    }
//
//    // ----- helpers -----
//
//    /** Compute Top-N for a single publisher from a corpus (no drops assumed). */
//    private static List<Integer> computeTopNForPublisher(
//            List<Timed<Event<Long, Integer>>> corpus, long publisher, Instant windowStart, Instant now, int n) {
//        // Keep only this publisher’s events within window (all are, given big window),
//        // then take N largest integers (descending).
//        return corpus.stream()
//                .filter(te -> te.value.getPublisherId() == publisher)
//                .filter(te -> !te.time.isBefore(windowStart) && !te.time.isAfter(now))
//                .map(te -> te.value.getData())
//                .sorted(Comparator.reverseOrder())
//                .limit(n)
//                .collect(Collectors.toList());
//    }
//
//    /**
//     * Simple pair: a value tagged with an event-time.
//     */
//    private record Timed<T>(Instant time, T value) { }
//
//    @Test
//    public void concurrent_additions_within_each_corpus_are_consistent() throws Exception {
//        Duration window = Duration.ofHours(1);
//        final EventStore<Long, Integer> store = new WindowedEventStore<>(
//                N, window, Duration.ofHours(24), 10_000, Integer::compareTo);
//
//        // Two publishers; each will be written by multiple threads concurrently.
//        final long A = 101L, B = 202L;
//        final Instant base = Instant.parse("2025-01-01T00:00:00Z");
//        final int eventsPerPub = 300;                 // total 600 + a couple of dup IDs
//        final int writersPerPub = 3;                  // concurrent writers per publisher
//        final int totalWriterThreads = writersPerPub * 2;
//
//        // Build deterministic corpora (strictly increasing times within each publisher).
//        List<Timed<Event<Long, Integer>>> corpusA = new ArrayList<>(eventsPerPub + 2);
//        List<Timed<Event<Long, Integer>>> corpusB = new ArrayList<>(eventsPerPub + 2);
//
//        for (int i = 0; i < eventsPerPub; i++) {
//            int vA = 1 + (i * 17) % 5000;
//            int vB = 1 + (i * 29) % 5000;
//            corpusA.add(new Timed<>(base.plusSeconds(i), ev("A-" + i, A, vA)));
//            corpusB.add(new Timed<>(base.plusSeconds(i), ev("B-" + i, B, vB)));
//        }
//        // Add explicit duplicate IDs (should be deduped)
//        corpusA.add(new Timed<>(base.plusSeconds(5), ev("A-DUP", A, 9999)));
//        corpusA.add(new Timed<>(base.plusSeconds(6), ev("A-DUP", A, 1234))); // duplicate ID; ignored
//        corpusB.add(new Timed<>(base.plusSeconds(7), ev("B-DUP", B, 8888)));
//        corpusB.add(new Timed<>(base.plusSeconds(8), ev("B-DUP", B, 7777))); // duplicate ID; ignored
//
//        // Reference Top-N per publisher computed from full corpora (with ID dedup).
//        final Instant queryNow = base.plus(window);
//        Map<Long, List<Integer>> expected = new HashMap<>();
//        Instant windowStart = queryNow.minus(window);
//        expected.put(A, computeTopN(corpusA, A, windowStart, queryNow, N));
//        expected.put(B, computeTopN(corpusB, B, windowStart, queryNow, N));
//
//        // Partition each into disjoint chunks
//        List<List<Timed<Event<Long, Integer>>>> partsA = partition(corpusA, writersPerPub);
//        List<List<Timed<Event<Long, Integer>>>> partsB = partition(corpusB, writersPerPub);
//
//        ExecutorService pool = Executors.newFixedThreadPool(totalWriterThreads + 1);
//        CountDownLatch start = new CountDownLatch(1);
//        CountDownLatch writersDone = new CountDownLatch(totalWriterThreads);
//        AtomicBoolean keepQuerying = new AtomicBoolean(true);
//
//        // Spawn concurrent writers for the SAME publisher A
//        for (List<Timed<Event<Long, Integer>>> part : partsA) {
//            pool.submit(() -> {
//                try {
//                    start.await();
//                    for (var te : part) store.onEvent(te.value, te.time);
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                    fail("Writer A interrupted");
//                } finally {
//                    writersDone.countDown();
//                }
//            });
//        }
//        // Spawn concurrent writers for the SAME publisher B
//        for (List<Timed<Event<Long, Integer>>> part : partsB) {
//            pool.submit(() -> {
//                try {
//                    start.await();
//                    for (var te : part) store.onEvent(te.value, te.time);
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                    fail("Writer B interrupted");
//                } finally {
//                    writersDone.countDown();
//                }
//            });
//        }
//
//        // One query thread polling both publishers during ingestion (shape checks only)
//        pool.submit(() -> {
//            try {
//                start.await();
//                while (keepQuerying.get()) {
//                    List<Integer> qa = store.query(A, base.plusSeconds(1800));
//                    List<Integer> qb = store.query(B, base.plusSeconds(1800));
//                    assertTrue(isSortedDesc(qa) && qa.size() <= N);
//                    assertTrue(isSortedDesc(qb) && qb.size() <= N);
//                    Thread.sleep(1);
//                }
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//            }
//        });
//
//        // Go!
//        start.countDown();
//        writersDone.await();
//        keepQuerying.set(false);
//        pool.shutdown();
//        pool.awaitTermination(5, TimeUnit.SECONDS);
//
//        // Final exact checks vs reference
//        assertEquals(expected.get(A), store.query(A, queryNow));
//        assertEquals(expected.get(B), store.query(B, queryNow));
//    }
//
//    // ---- helpers ----
//
//    private static List<Integer> computeTopN(
//            List<Timed<Event<Long, Integer>>> corpus, long publisher, Instant windowStart, Instant now, int n) {
//        // Dedup by (publisher,eventId): keep first occurrence
//        Map<String, Timed<Event<Long, Integer>>> byId = new HashMap<>();
//        for (var te : corpus) {
//            if (te.value.getPublisherId() != publisher) continue;
//            if (te.time.isBefore(windowStart) || te.time.isAfter(now)) continue;
//            byId.putIfAbsent(te.value.getEventId(), te);
//        }
//        return byId.values().stream()
//                .map(t -> t.value.getData())
//                .sorted(Comparator.reverseOrder())
//                .limit(n)
//                .collect(Collectors.toList());
//    }
//
//    private static List<List<Timed<Event<Long, Integer>>>> partition(
//            List<Timed<Event<Long, Integer>>> list, int parts) {
//        List<List<Timed<Event<Long, Integer>>>> out = new ArrayList<>(parts);
//        int size = list.size();
//        int base = size / parts, extra = size % parts;
//        int idx = 0;
//        for (int i = 0; i < parts; i++) {
//            int len = base + (i < extra ? 1 : 0);
//            out.add(list.subList(idx, idx + len));
//            idx += len;
//        }
//        return out;
//    }
//
//    private static boolean isSortedDesc(List<Integer> xs) {
//        for (int i = 1; i < xs.size(); i++) if (xs.get(i - 1) < xs.get(i)) return false;
//        return true;
//    }
//}
