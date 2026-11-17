package com.shivam151990.random;

import java.util.Objects;

/**
 * Represents an immutable event with an event ID, publisher ID, and data.
 *
 * @param <P> publisher id
 * @param <D> data
 */
public class Event<P, D> {

    private final String eventId;
    private final P publisherId;
    private final D data;

    /**
     * Creates a new event.
     *
     * @param eventId       the event ID
     * @param publisherId   the publisher ID for the event
     * @param data          the event data
     */
    public Event(String eventId, P publisherId, D data) {
        this.eventId = eventId;
        this.publisherId = publisherId;
        this.data = data;
    }

    public String getEventId() {
        return eventId;
    }

    public P getPublisherId() {
        return publisherId;
    }

    public D getData() {
        return data;
    }

    @Override
    public String toString() {
        return "Event{" +
                "eventId='" + eventId + '\'' +
                ", publisherId=" + publisherId +
                ", data=" + data +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Event<?, ?> other)) return false;
        return Objects.equals(eventId, other.eventId)
                && Objects.equals(publisherId, other.publisherId)
                && Objects.equals(data, other.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eventId, publisherId, data);
    }
}
