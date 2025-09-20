package org.example;

public class NotificationFactory {

    public static Notification create(String type, String address) {
        if (type.equalsIgnoreCase("EMAIL")) {
            return new EmailNotification(address);
        } else if (type.equalsIgnoreCase("SMS")) {
            return new SMSNotification(address);
        } else {
            throw new RuntimeException("Unknown type: " + type);
        }
    }
}