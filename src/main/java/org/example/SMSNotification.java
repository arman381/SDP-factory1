package org.example;

public class SMSNotification implements Notification {
    private String phone;

    public SMSNotification(String phone) {
        this.phone = phone;
    }

    @Override
    public void send(String message) {
        System.out.println("📱 SMS to " + phone + ": " + message);
    }
}