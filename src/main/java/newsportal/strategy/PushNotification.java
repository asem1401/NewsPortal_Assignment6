package newsportal.strategy;

public class PushNotification implements NotificationStrategy {
    @Override
    public void sendNotification(String userName, String message) {
        System.out.println("🔔 Push to " + userName + ": " + message);
    }
}
