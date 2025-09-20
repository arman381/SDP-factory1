package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Factory Pattern Demo ===");

        // Создаем уведомления через фабрику
        Notification email = NotificationFactory.create("EMAIL", "user@mail.com");
        Notification sms = NotificationFactory.create("SMS", "+79123456789");

        // Отправляем сообщения
        email.send("Привет! Как дела?");
        sms.send("Ваш код: 1234");
    }
}