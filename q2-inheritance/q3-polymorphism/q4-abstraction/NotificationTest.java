// Sharon Kwakye
// 22466365
// The faculty sends notices to students by SMS, email and app push notification. The code that sends them should depend only on the general idea of a notification, not on how each channel works.

public class NotificationTest {
    public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsMessage =
                "Reminder: Final semester examinations begin next Monday at 8:00 AM. "
                + "Please bring your student ID card, examination timetable, and approved "
                + "stationery to your assigned hall at least 30 minutes early.";

        // Valid notifications (one of each channel)
        service.add(new SmsNotification("0241234567", "Lab session moved to Room 204."));
        service.add(new EmailNotification("ama.mensah@ug.edu.gh", "Your updated syllabus is now available on the portal."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "Library book due tomorrow."));

        // SMS longer than 160 characters (2 segments -> GHS 0.10)
        service.add(new SmsNotification("0559876543", longSmsMessage));

        // Invalid recipient (bad email format)
        service.add(new EmailNotification("invalid-email-address", "Missing exam registration."));

        System.out.println("=== Sending All Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-28 08:00");
    }
}
}
