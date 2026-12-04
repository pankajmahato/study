package com.shivam151990.lld.notification_service_v2.service;

public class Push implements NotificationChannel {
    @Override
    public void send(String msg) {
        System.out.println("PUSH: " + msg);
    }
}
