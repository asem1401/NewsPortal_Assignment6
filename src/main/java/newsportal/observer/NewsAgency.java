package newsportal.observer;

import java.util.ArrayList;
import java.util.List;

public class NewsAgency {
    private String name;
    private List<Subscriber> subscribers = new ArrayList<>();

    public NewsAgency(String name) {
        this.name = name;
    }

    public void addSubscriber(Subscriber sub) {
        subscribers.add(sub);
        System.out.println(sub.getName() + " subscribed to " + name);
    }

    public void removeSubscriber(Subscriber sub) {
        subscribers.remove(sub);
        System.out.println(sub.getName() + " unsubscribed from " + name);
    }

    public void publishArticle(String news) {
        System.out.println("\n📰 " + name + " publishes: " + news);
        notifyAllSubscribers(news);
    }

    private void notifyAllSubscribers(String news) {
        for (Subscriber sub : subscribers) {
            sub.update(news);
        }
    }
}
