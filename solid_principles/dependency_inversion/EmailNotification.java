package solid_principles.dependency_inversion;

public class EmailNotification implements Notification{
//    String notification;
//    public EmailNotification(String message){
//        this.notification = message;
//    }

    @Override
    public void displayNotification(String notification) {
        System.out.println("Email Notification: "+ notification);
    }
}
