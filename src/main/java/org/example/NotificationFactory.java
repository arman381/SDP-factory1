package org.example;

public class NotificationFactory {

    public static Object createNotification(String type, String recipient) {
        switch (type.toUpperCase()) {
            case "EMAIL":
                return new EmailNotification(recipient);
            case "SMS":
                return new SMSNotification(recipient);
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}