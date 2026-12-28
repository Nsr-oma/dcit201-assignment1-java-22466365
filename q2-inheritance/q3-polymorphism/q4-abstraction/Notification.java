// Sharon Kwakye
// 22466365
// Question 4 - Abstraction

public class Notification {
    public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient cannot be blank.");
        }
        if (message == null) {
            throw new IllegalArgumentException("Message cannot be null.");
        }
        this.recipient = recipient.trim();
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return String.format("[%s] Failed to send to '%s': invalid recipient.", getChannel(), recipient);
        }
        String preview = message.length() > 30
                ? message.substring(0, 30) + "..."
                : message;
        return String.format(
                "[%s] To: %s | Msg: \"%s\" | Cost: GHS %.2f",
                getChannel(),
                recipient,
                preview,
                getCost()
        );
    }
}
}
