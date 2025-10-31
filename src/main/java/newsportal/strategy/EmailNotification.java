package newsportal.strategy;

public class EmailNotification implements NotificationStrategy {
    @Override
    public void sendNotification(String userName, String message) {
        System.out.println("📧 Email to " + userName + ": " + message);
    }
}
