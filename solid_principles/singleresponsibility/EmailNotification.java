package solid_principles.singleresponsibility;

public class EmailNotification implements Notification{
    @Override
    public void sendNotification() {
        System.out.println("Email Notification");
    }
}
