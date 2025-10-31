package newsportal.strategy;

public class SMSNotification implements NotificationStrategy {
    @Override
    public void sendNotification(String userName, String message) {
        System.out.println("📱 SMS to " + userName + ": " + message);
    }
}
