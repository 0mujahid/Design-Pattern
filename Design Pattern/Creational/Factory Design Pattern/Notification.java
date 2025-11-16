public interface Notification {

void notifyUser();
    
}
class EmailNotification implements Notification{
    @Override
    public void notifyUser(){
        System.out.println("Sending Email Notification to User");
    }
}
class SMSNotification implements Notification{
    @Override
    public void notifyUser(){
        System.out.println("Sending SMS Notification to User");
    }
}
class NotificationFactory{
    public Notification geNotification(String NotificationType){
        if(NotificationType == null){
            return null;
        }
        if(NotificationType.equalsIgnoreCase("EMAIL")){
            return new EmailNotification();
        }else if(NotificationType.equalsIgnoreCase("SMS")){
            return new SMSNotification();
        }
        return null;
    }
}
