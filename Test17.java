class Notification {
    void send() {
        System.out.println("Sending notification...");
    }
}

// Email subclass
class Email extends Notification {
    void send() {
        System.out.println("Sending Email notification");
    }
}

// SMS subclass
class SMS extends Notification {
    void send() {
        System.out.println("Sending SMS notification");
    }
}

// Push subclass
class Push extends Notification {
    void send() {
        System.out.println("Sending Push notification");
    }
}

// Main class
public class Test17{
    public static void main(String[] args) {

        // Base class reference
        Notification n;

        // Email notification
        n = new Email();
        n.send();

        // SMS notification
        n = new SMS();
        n.send();

        // Push notification
        n = new Push();
        n.send();
    }
}