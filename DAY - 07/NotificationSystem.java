class Notification {

    void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationSystem {

    // Method accepting Notification reference
    static void send(Notification notification, String message) {

        notification.sendNotification(message);
    }

    public static void main(String[] args) {

        Notification email = new EmailNotification();
        Notification sms = new SMSNotification();
        Notification push = new PushNotification();

        send(email, "Welcome to our organization!");
        send(sms, "Your meeting starts at 10 AM.");
        send(push, "You have a new application update.");
    }
}
