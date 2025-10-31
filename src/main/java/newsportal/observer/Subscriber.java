package newsportal.observer;

import newsportal.decorator.NotificationDecorator;
import newsportal.strategy.NotificationStrategy;

public class Subscriber {
    private String name;
    private NotificationStrategy strategy;
    private NotificationDecorator decorator;

    public Subscriber(String name, NotificationStrategy strategy) {
        this.name = name;
        this.strategy = strategy;
    }

    public void update(String news) {
        String message = news;
        if (decorator != null) {
            message = decorator.decorate(message);
        }
        strategy.sendNotification(name, message);
    }

    public void setStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setDecorator(NotificationDecorator decorator) {
        this.decorator = decorator;
    }

    public String getName() {
        return name;
    }
}
