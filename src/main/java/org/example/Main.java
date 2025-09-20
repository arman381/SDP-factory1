package org.example;

public class Main {
    public static void main(String[] args) {

        EmailNotification email = (EmailNotification) NotificationFactory.createNotification("EMAIL", "arman@gmail.com");
        SMSNotification sms = (SMSNotification) NotificationFactory.createNotification("SMS", "+77072007508");

        email.send("Привет, как дела?");
        sms.send("Ваш код: 2048");

        
    }
}