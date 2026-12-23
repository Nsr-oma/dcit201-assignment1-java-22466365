// Sharon Kwakye
// 22466365
// The faculty sends notices to students by SMS, email and app push notification. The code that sends them should depend only on the general idea of a notification, not on how each channel works.

public class NotificationService {
    import java.util.ArrayList;
    import java.util.List;

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        if (notification == null) {
            throw new IllegalArgumentException("Notification cannot be null.");
        }
        notifications.add(notification);
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification notification : notifications) {
            String result = notification.send();
            System.out.println(result);
            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }
        return totalCost;
    }

    public List<String> scheduleAll(String dateTime) {
        List<String> results = new ArrayList<>();
        for (Notification notification : notifications) {
            if (notification.isValidRecipient() && notification instanceof Schedulable schedulable) {
                String scheduled = schedulable.schedule(dateTime);
                System.out.println(scheduled);
                results.add(scheduled);
            }
        }
        return results;
    }
}
}
