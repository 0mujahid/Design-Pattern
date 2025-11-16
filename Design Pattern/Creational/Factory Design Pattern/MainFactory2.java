public class MainFactory2 {
    public static void main(String[] args) {
    NotificationFactory factory = new NotificationFactory();
    Notification n1 =factory.geNotification("Email");
    n1.notifyUser();
    //Notification n2 = factory.geNotification("SMS");
    //n2.notifyUser();
    }
    
}
