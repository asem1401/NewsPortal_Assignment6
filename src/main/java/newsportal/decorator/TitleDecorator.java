package newsportal.decorator;

public class TitleDecorator extends NotificationDecorator {

    public TitleDecorator() {}

    public TitleDecorator(NotificationDecorator innerDecorator) {
        super(innerDecorator);
    }

    public TitleDecorator(EmojiDecorator innerDecorator) {
    }

    @Override
    protected String applyDecoration(String message) {
        return "[Breaking News] " + message;
    }
}