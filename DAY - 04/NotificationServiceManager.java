import java.util.ArrayList;

class BaseNotification {
    String recipient;
    String message;

    // Constructor
    BaseNotification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Copy constructor
    BaseNotification(BaseNotification other) {
        this.recipient = other.recipient;
        this.message = other.message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailAlert extends BaseNotification {
    String subject;
    boolean attachment;

    // Constructor
    EmailAlert(String recipient, String message,
               String subject, boolean attachment) {

        super(recipient, message);

        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailAlert(EmailAlert other) {
        super(other);

        this.subject = other.subject;
        this.attachment = other.attachment;
    }

    @Override
    void send() {
        System.out.println("\n--- EMAIL NOTIFICATION ---");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSAlert extends BaseNotification {
    String phoneNumber;
    int characterLimit;

    // Constructor
    SMSAlert(String recipient, String message,
             String phoneNumber, int characterLimit) {

        super(recipient, message);

        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    // Copy constructor
    SMSAlert(SMSAlert other) {
        super(other);

        this.phoneNumber = other.phoneNumber;
        this.characterLimit = other.characterLimit;
    }

    @Override
    void send() {

        System.out.println("\n--- SMS NOTIFICATION ---");

        // Truncate message if it exceeds character limit
        String smsMessage = message;

        if (smsMessage.length() > characterLimit) {
            smsMessage = smsMessage.substring(0, characterLimit);
        }

        System.out.println("Recipient: " + recipient);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Message: " + smsMessage);
        System.out.println("Character Limit: " + characterLimit);
    }
}

class PushAlert extends BaseNotification {
    String deviceID;
    String priority;

    // Constructor
    PushAlert(String recipient, String message,
              String deviceID, String priority) {

        super(recipient, message);

        this.deviceID = deviceID;
        this.priority = priority;
    }

    // Copy constructor
    PushAlert(PushAlert other) {
        super(other);

        this.deviceID = other.deviceID;
        this.priority = other.priority;
    }

    @Override
    void send() {
        System.out.println("\n--- PUSH NOTIFICATION ---");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationServiceManager {

    public static void main(String[] args) {

        // Common message
        String recipient = "Arun";
        String message = "Your order has been successfully placed. Thank you for shopping with us!";

        // Create notifications for all three channels
        EmailAlert email = new EmailAlert(
            recipient, message,
            "Order Confirmation", true
        );

        SMSAlert sms = new SMSAlert(
            recipient, message,
            "9876543210", 40
        );

        PushAlert push = new PushAlert(
            recipient, message,
            "DEVICE101", "High"
        );

        // Store notifications in one collection
        ArrayList<BaseNotification> notifications = new ArrayList<>();

        notifications.add(email);
        notifications.add(sms);
        notifications.add(push);

        System.out.println("===== ORIGINAL NOTIFICATIONS =====");

        for (BaseNotification notification : notifications) {
            notification.send();
        }

        // Create copies using copy constructors
        EmailAlert emailCopy = new EmailAlert(email);
        SMSAlert smsCopy = new SMSAlert(sms);
        PushAlert pushCopy = new PushAlert(push);

        System.out.println("\n===== COPIED NOTIFICATIONS =====");

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
