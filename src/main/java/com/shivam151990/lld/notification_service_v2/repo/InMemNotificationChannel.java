package com.shivam151990.lld.notification_service_v2.repo;

import com.shivam151990.lld.notification_service_v2.model.Event;
import com.shivam151990.lld.notification_service_v2.model.User;
import com.shivam151990.lld.notification_service_v2.service.Email;
import com.shivam151990.lld.notification_service_v2.service.NotificationChannel;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class InMemNotificationChannel implements NotificationRepo {

    private Map<User, NotificationChannel> pref;
    private Set<String> events;
    private final NotificationChannel DEFAULT;

    public InMemNotificationChannel() {
        this.pref = new HashMap<>();
        this.events = new HashSet<>();
        this.DEFAULT = new Email();
    }

    @Override
    public void setPreference(User user, NotificationChannel channel) {
        pref.put(user, channel);
    }

    @Override
    public NotificationChannel getPreference(User user) {
        if (pref.containsKey(user)) {
            return pref.get(user);
        }
        return DEFAULT;
    }

    @Override
    public boolean canProcess(Event event) {
        return !events.contains(event.getEventId());
    }

    @Override
    public void saveProcessed(Event event) {
        events.add(event.getEventId());
    }
}
