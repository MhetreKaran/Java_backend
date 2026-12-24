
class Notification {
    public void sendmessage() {
        System.out.println("Message sent");
    }
}

class EmailNotification extends Notification {
    @Override
    public void sendmessage() {
        System.out.println("Email notification sent successfully!");
    }
}

class SMSNotification extends Notification {
    @Override
    public void sendmessage() {
        System.out.println("SMS notification sent successfully!");
    }
}

class PushNotification extends Notification {
    @Override
    public void sendmessage() {
        System.out.println("Push notification sent successfully!");
    }
}

public class Main {
    public static void main(String[] args) {

        Notification notification1 = new EmailNotification();
        Notification notification2 = new SMSNotification();
        Notification notification3 = new PushNotification();

        notification1.sendmessage();
        notification2.sendmessage();
        notification3.sendmessage();
    }
}
