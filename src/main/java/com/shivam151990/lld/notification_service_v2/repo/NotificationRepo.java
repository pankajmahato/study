package com.shivam151990.lld.notification_service_v2.repo;

import com.shivam151990.lld.notification_service_v2.model.Event;
import com.shivam151990.lld.notification_service_v2.model.User;
import com.shivam151990.lld.notification_service_v2.service.NotificationChannel;

public interface NotificationRepo {
    void setPreference(User user, NotificationChannel channel);

    NotificationChannel getPreference(User user);

    boolean canProcess(Event event);

    void saveProcessed(Event event);
}
