package solid_principles.dependency_inversion;

public class SmsNotification implements Notification{
//    String notifiacation;
//    public SmsNotification(String notifiacation){
//        this.notifiacation = notifiacation;
//    }

    @Override
    public void displayNotification(String notification) {
        System.out.println("SMS Notification: "+ notification);
    }
}
