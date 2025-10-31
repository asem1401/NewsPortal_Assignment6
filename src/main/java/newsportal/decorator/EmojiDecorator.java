package newsportal.decorator;

public class EmojiDecorator extends NotificationDecorator {

    public EmojiDecorator() {}

    public EmojiDecorator(NotificationDecorator innerDecorator) {
        super(innerDecorator);
    }

    @Override
    protected String applyDecoration(String message) {
        return message + " 😊✨";
    }
}