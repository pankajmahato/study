package com.shivam151990.lld.notification_service_v2;

import com.shivam151990.lld.notification_service_v2.model.Event;
import com.shivam151990.lld.notification_service_v2.model.NotificationType;
import com.shivam151990.lld.notification_service_v2.model.User;
import com.shivam151990.lld.notification_service_v2.repo.InMemNotificationChannel;
import com.shivam151990.lld.notification_service_v2.repo.NotificationRepo;
import com.shivam151990.lld.notification_service_v2.service.NotificationChannel;
import com.shivam151990.lld.notification_service_v2.service.NotificationService;
import com.shivam151990.lld.notification_service_v2.service.Push;
import com.shivam151990.lld.notification_service_v2.service.SMS;

/**
 * Runner that walks through each README requirement.
 */
public class NotificationRunner {

    public static void main(String[] args) {
        NotificationRepo repo = new InMemNotificationChannel();
        NotificationService service = new NotificationService(repo);

        User alice = new User("u1", "Alice");
        User bob = new User("u2", "Bob");
        User carol = new User("u3", "Carol");

        // Req 1 + 3: channels and user preferences
        section("Req 1 & 3: channels and preferences");
        repo.setPreference(alice, new SMS());
        repo.setPreference(bob, new Push());
        service.sendNotification(new Event("e1", NotificationType.ORDER_PLACED, "Order #101 placed"), alice);
        service.sendNotification(new Event("e2", NotificationType.ORDER_PLACED, "Order #102 placed"), bob);
        service.sendNotification(new Event("e3", NotificationType.ORDER_PLACED, "Order #103 placed"), carol); // no preference -> default Email

        // Req 2: different notification types
        section("Req 2: notification types");
        service.sendNotification(new Event("e4", NotificationType.PAYMENT_SUCCESSFUL, "Payment for #101 received"), alice);
        service.sendNotification(new Event("e5", NotificationType.ORDER_SHIPPED, "Order #101 shipped"), alice);

        // Req 3: a new User object with the same id still finds the saved preference
        section("Req 3: preference lookup by userId");
        service.sendNotification(new Event("e6", NotificationType.ORDER_SHIPPED, "Order #102 shipped"), new User("u2", "Bob"));

        // Req 4: retry - channel fails twice, succeeds on the 3rd attempt
        section("Req 4: retry on failure");
        repo.setPreference(carol, new FlakyChannel(2));
        service.sendNotification(new Event("e7", NotificationType.PAYMENT_SUCCESSFUL, "Payment for #103 received"), carol);

        // Req 4: retries exhausted - channel always fails
        section("Req 4: retries exhausted");
        repo.setPreference(carol, new FlakyChannel(Integer.MAX_VALUE));
        try {
            service.sendNotification(new Event("e8", NotificationType.ORDER_SHIPPED, "Order #103 shipped"), carol);
        } catch (RuntimeException ex) {
            System.out.println("Failed as expected: " + ex.getMessage() + " (cause: " + ex.getCause().getMessage() + ")");
        }

        // Req 5: new channel added without touching existing code (lambda implements the interface)
        section("Req 5: new channel (WhatsApp) without code changes");
        NotificationChannel whatsApp = msg -> System.out.println("WHATSAPP: " + msg);
        repo.setPreference(alice, whatsApp);
        service.sendNotification(new Event("e9", NotificationType.ORDER_PLACED, "Order #104 placed"), alice);

        // Req 6: duplicate event is not sent again
        section("Req 6: duplicate prevention");
        Event duplicate = new Event("e10", NotificationType.ORDER_PLACED, "Order #105 placed");
        service.sendNotification(duplicate, bob);
        service.sendNotification(duplicate, bob);   // should print "already processed"
    }

    private static void section(String title) {
        System.out.println("\n--- " + title + " ---");
    }

    /** Test channel that fails the first {@code failures} attempts, then succeeds. */
    private static class FlakyChannel implements NotificationChannel {
        private final int failures;
        private int attempts;

        FlakyChannel(int failures) {
            this.failures = failures;
        }

        @Override
        public void send(String msg) {
            attempts++;
            if (attempts <= failures) {
                System.out.println("FLAKY: attempt " + attempts + " failed");
                throw new RuntimeException("delivery failed on attempt " + attempts);
            }
            System.out.println("FLAKY: attempt " + attempts + " succeeded -> " + msg);
        }
    }
}
