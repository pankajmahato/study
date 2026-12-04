package com.shivam151990.lld.notification_service_v2.service;

public class Email implements NotificationChannel {
    @Override
    public void send(String msg) {
        System.out.println("EMAIL: " + msg);
    }
}
