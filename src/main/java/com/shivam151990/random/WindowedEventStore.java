package com.shivam151990.random;

import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * A windowed, per-publisher event store that maintains the Top-N values within a
 * sliding event-time window.
 *
 * @param <P> publisher id
 * @param <D> data
 */
public final class WindowedEventStore<P, D> implements EventStore<P, D> {

    /** N for the top-N data(s) to be returned by {@link #query}. */
    private final int n;
    /** Duration of the event-time window. */
    private final Duration window;
    /** Max allowed lateness of event per publisher. */
    private final Duration allowedLateness;
    /** Max number of events in memory per publisher. */
    private final int capPerPublisher;
    /** Comparator for the data. */
    private final Comparator<D> dataComparator;

    /** Eviction order: least impactful first (data asc, time asc, eventId asc). */
    private final Comparator<Entry<D>> impactOrder;
    /** Per-publisher state; each value is guarded by its own monitor. */
    private final ConcurrentMap<P, PublisherState<D>> publishers = new ConcurrentHashMap<>();

    public WindowedEventStore(int n,
                              Duration window,
                              Duration allowedLateness,
                              int capPerPublisher,
                              Comparator<D> dataComparator) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0: " + n);
        }
        if (capPerPublisher < 1) {
            throw new IllegalArgumentException("capPerPublisher must be >= 1: " + capPerPublisher);
        }
        this.n = n;
        this.window = Objects.requireNonNull(window, "window");
        this.allowedLateness = Objects.requireNonNull(allowedLateness, "allowedLateness");
        if (window.isNegative()) {
            throw new IllegalArgumentException("window must be >= 0: " + window);
        }
        if (allowedLateness.isNegative()) {
            throw new IllegalArgumentException("allowedLateness must be >= 0: " + allowedLateness);
        }
        this.capPerPublisher = capPerPublisher;
        this.dataComparator = Objects.requireNonNull(dataComparator, "dataComparator");

        this.impactOrder = Comparator
                .<Entry<D>, D>comparing(e -> e.data, this.dataComparator)
                .thenComparing(e -> e.time)
                .thenComparing(e -> e.eventId);
    }

    @Override
    public void onEvent(Event<P, D> event, Instant eventTime) {
        Objects.requireNonNull(event, "event");
        Objects.requireNonNull(eventTime, "eventTime");
        P publisherId = Objects.requireNonNull(event.getPublisherId(), "publisherId");
        String eventId = Objects.requireNonNull(event.getEventId(), "eventId");

        // __define-ocg__ : route to the publisher's isolated state (created lazily).
        PublisherState<D> varOcg = publishers.computeIfAbsent(publisherId, k -> new PublisherState<>(impactOrder));

        synchronized (varOcg) {
            ingestLocked(varOcg, eventId, event.getData(), eventTime);
        }
    }

    @Override
    public List<D> query(P publisherId, Instant now) {
        Objects.requireNonNull(now, "now");
        if (n == 0 || publisherId == null) {
            return List.of();
        }
        PublisherState<D> state = publishers.get(publisherId);
        if (state == null) {
            return List.of();
        }

        // Inclusive window: (now - window) <= eventTime <= now
        final Instant varFiltersCg = now.minus(window);
        List<D> result = new ArrayList<>(n);

        synchronized (state) {
            // Walk from largest data downwards; stop as soon as we have N.
            for (Entry<D> e : state.byImpact.descendingSet()) {
                if (!e.time.isBefore(varFiltersCg) && !e.time.isAfter(now)) {
                    result.add(e.data);
                    if (result.size() == n) {
                        break;
                    }
                }
            }
        }
        return Collections.unmodifiableList(result);
    }

    // ------------------------------------------------------------------ internals

    /** Must be called while holding {@code s}'s monitor. */
    private void ingestLocked(PublisherState<D> s, String eventId, D data, Instant eventTime) {
        // 1) Dedup on (publisher, eventId).
        if (s.byId.containsKey(eventId)) {
            return;
        }
        // 2) Per-publisher allowed lateness (watermark is inclusive).
        if (s.maxSeen != null && eventTime.isBefore(s.maxSeen.minus(allowedLateness))) {
            return;
        }
        // 3) Advance this publisher's event time and prune what slid out of the window.
        if (s.maxSeen == null || eventTime.isAfter(s.maxSeen)) {
            s.maxSeen = eventTime;
            pruneLocked(s);
        }
        // 4) Accepted but already outside the retention horizon: never queryable, skip.
        if (eventTime.isBefore(s.maxSeen.minus(window))) {
            return;
        }
        // 5) Insert, then enforce capacity (the incoming event may itself be evicted).
        s.add(new Entry<>(eventId, data, eventTime));
        while (s.byId.size() > capPerPublisher) {
            s.remove(s.byImpact.first());
        }
    }

    /** Drop events older than maxSeen - window. Must hold {@code s}'s monitor. */
    private void pruneLocked(PublisherState<D> s) {
        // __define-pcb__ : retention horizon for this publisher.
        final Instant varPcb = s.maxSeen.minus(window);
        while (!s.byTime.isEmpty() && s.byTime.first().time.isBefore(varPcb)) {
            s.remove(s.byTime.first());
        }
    }

    /** Immutable retained event; eventId is unique within a publisher's retained set. */
    private static final class Entry<D> {
        final String eventId;
        final D data;
        final Instant time;

        Entry(String eventId, D data, Instant time) {
            this.eventId = eventId;
            this.data = data;
            this.time = time;
        }
    }

    /** Mutable per-publisher state; all access is guarded by this object's monitor. */
    private static final class PublisherState<D> {
        private static final Comparator<Entry<?>> TIME_ORDER =
                Comparator.<Entry<?>, Instant>comparing(e -> e.time).thenComparing(e -> e.eventId);

        final Map<String, Entry<D>> byId = new HashMap<>();
        final TreeSet<Entry<D>> byImpact;
        final TreeSet<Entry<D>> byTime = new TreeSet<>(TIME_ORDER);
        /** Max event time accepted so far for this publisher (null until first event). */
        Instant maxSeen;

        PublisherState(Comparator<Entry<D>> impactOrder) {
            this.byImpact = new TreeSet<>(impactOrder);
        }

        void add(Entry<D> e) {
            byId.put(e.eventId, e);
            byImpact.add(e);
            byTime.add(e);
        }

        void remove(Entry<D> e) {
            byId.remove(e.eventId);
            byImpact.remove(e);
            byTime.remove(e);
        }
    }
}
