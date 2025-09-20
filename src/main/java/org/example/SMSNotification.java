package org.example;

public class SMSNotification {
    private String phoneNumber;

    public SMSNotification(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void send(String message) {
        System.out.println("SMS to " + phoneNumber + ": " + message);
    }

    public String getType() {
        return "SMS";
    }
}