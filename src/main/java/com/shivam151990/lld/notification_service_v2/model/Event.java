package com.shivam151990.lld.notification_service_v2.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Event {
    private String eventId;
    private NotificationType type;
    private String msg;
}
