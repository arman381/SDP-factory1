package org.example;

public class EmailNotification {
    private String email;

    public EmailNotification(String email) {
        this.email = email;
    }

    public void send(String message) {
        System.out.println("Email to " + email + ": " + message);
    }

    public String getType() {
        return "EMAIL";
    }
}