package newsportal;

import newsportal.decorator.*;
import newsportal.factory.SubscriberFactory;
import newsportal.observer.NewsAgency;
import newsportal.observer.Subscriber;
import newsportal.strategy.*;

public class Main {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency("AITU Daily");

        Subscriber user1 = SubscriberFactory.createSubscriber("Alice", new EmailNotification());
        Subscriber user2 = SubscriberFactory.createSubscriber("Bob", new SMSNotification());
        Subscriber user3 = SubscriberFactory.createSubscriber("Charlie", new PushNotification());

        agency.addSubscriber(user1);
        agency.addSubscriber(user2);
        agency.addSubscriber(user3);

        user1.setDecorator(new TitleDecorator(new EmojiDecorator()));
        user2.setDecorator(new EmojiDecorator());
        user3.setDecorator(new TitleDecorator());

        agency.publishArticle("AI Revolution in Kazakhstan!");

        System.out.println("\n--- Bob switches from SMS to Email ---");
        user2.setStrategy(new EmailNotification());

        agency.publishArticle("Breaking: New IT Campus Opens in Astana");
    }
}
