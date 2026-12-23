// Sharon Kwakye
// 22466365
// The faculty sends notices to students by SMS, email and app push notification. The code that sends them should depend only on the general idea of a notification, not on how each channel works.

public abstract class EmailNotification {
    public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        int atIndex = address.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        int dotIndex = address.indexOf('.', atIndex + 1);
        return dotIndex > atIndex + 1 && dotIndex < address.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[Email] Scheduled for %s to %s.", dateTime, getRecipient());
    }
}
}
