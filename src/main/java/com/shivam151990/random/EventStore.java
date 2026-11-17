package com.shivam151990.random;

import java.time.Instant;
import java.util.List;

/**
 * A generic event store that can ingest events and query the top values per publisher
 * according to event-time semantics.
 *
 * @param <P> publisher id
 * @param <D> data
 */
public interface EventStore<P, D> {
    /**
     * Ingest a new event.
     *
     * @param event         event to ingest
     * @param eventTime     event-time timestamp
     */
    void onEvent(Event<P, D> event, Instant eventTime);

    /**
     * Return the top values for a given {@code publisherId} within the current event-time window.
     *
     * @param publisherId   the publisherId to query
     * @param now           the query event-time reference
     *
     * @return a list of top data(s) in descending order
     */
    List<D> query(P publisherId, Instant now);
}
