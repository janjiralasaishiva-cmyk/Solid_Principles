package solid_principles.singleresponsibility;

public class SingleResponsibility {
    static void main() {
        // there is only parent notification and the notification can be sms or can be email
        // so as peer single responsibility principle we need to use them in two different classes.
        // sms notification -> for sms
        // email notification -> for email.
        SMSNotification sms = new SMSNotification();
        EmailNotification email = new EmailNotification();
        sms.sendNotification();
        email.sendNotification();
    }
}
