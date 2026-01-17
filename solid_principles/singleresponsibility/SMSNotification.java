package solid_principles.singleresponsibility;

public class SMSNotification implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("SMS Notification");
    }
}
