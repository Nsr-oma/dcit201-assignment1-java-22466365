// Sharon Kwakye
// 22466365
// The faculty sends notices to students by SMS, email and app push notification. The code that sends them should depend only on the general idea of a notification, not on how each channel works.

public abstract class PushNotification {
    public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
}
