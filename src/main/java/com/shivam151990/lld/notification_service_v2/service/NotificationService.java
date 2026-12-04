package com.shivam151990.lld.notification_service_v2.service;

import com.shivam151990.lld.notification_service_v2.util.NotificationUtil;
import com.shivam151990.lld.notification_service_v2.model.Event;
import com.shivam151990.lld.notification_service_v2.model.User;
import com.shivam151990.lld.notification_service_v2.repo.NotificationRepo;

public class NotificationService {

    private NotificationRepo repo;
    private final int MAX_RETIRES = 3;
    private final int DELAY_MS = 3;

    public NotificationService(NotificationRepo repo) {
        this.repo = repo;
    }

    public void sendNotification(Event event, User user) {
        NotificationChannel preference = repo.getPreference(user);
        if (repo.canProcess(event)) {
            NotificationUtil.retry(() -> preference.send(event.getType() + ": " + event.getMsg()), MAX_RETIRES, DELAY_MS);
            repo.saveProcessed(event);
        } else {
            System.out.println("Event: " + event.getEventId() + " already processed");
        }
    }
}
