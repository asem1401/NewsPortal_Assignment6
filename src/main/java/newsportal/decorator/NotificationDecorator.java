package newsportal.decorator;

public abstract class NotificationDecorator {
    protected NotificationDecorator innerDecorator;

    public NotificationDecorator() {}

    public NotificationDecorator(NotificationDecorator innerDecorator) {
        this.innerDecorator = innerDecorator;
    }

    public String decorate(String message) {
        if (innerDecorator != null) {
            message = innerDecorator.decorate(message);
        }
        return applyDecoration(message);
    }

    protected abstract String applyDecoration(String message);
}