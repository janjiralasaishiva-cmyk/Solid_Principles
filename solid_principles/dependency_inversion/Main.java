package solid_principles.dependency_inversion;

public class Main {
    static void main() {
        // depeneds on the interface of Notification rather than the Notification class.
        // As for interface we need to implement only that is useful in all other implementations
        // SmsNotification for SMS
        // EmailNotification for Email
        SmsNotification sms = new SmsNotification();
        EmailNotification email = new EmailNotification();
        sms.displayNotification("Hello!!! ");
        email.displayNotification("Hello!!! ");
    }
}
