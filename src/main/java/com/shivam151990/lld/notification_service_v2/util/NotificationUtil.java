package com.shivam151990.lld.notification_service_v2.util;

import com.shivam151990.lld.notification_service_v2.service.RetryRun;

import java.util.concurrent.TimeUnit;

public class NotificationUtil {

    public static void retry(RetryRun func, final int MAX_RETIRES, final int DELAY_MS) {
        long delayMs = DELAY_MS;
        for (int run = 1; ; run++) {
            try {
                func.retryRun();
                break;
            } catch (Exception ex) {
                if (run == MAX_RETIRES) {
                    throw new RuntimeException("Exhausted retries", ex);
                }
                try {
                    TimeUnit.MILLISECONDS.sleep(delayMs);
                } catch (InterruptedException innerEx) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Interrupted during retry", innerEx);
                }
            }
            delayMs *= 2;
        }
    }
}
