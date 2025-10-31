package newsportal.factory;

import newsportal.observer.Subscriber;
import newsportal.strategy.NotificationStrategy;

public class SubscriberFactory {
    public static Subscriber createSubscriber(String name, NotificationStrategy strategy) {
        return new Subscriber(name, strategy);
    }
}
