// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q4 - Abstraction

import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Please attend the faculty meeting."));
        service.add(new EmailNotification("student@ug.edu.gh", "Your result is available."));
        service.add(new PushNotification("tok_device123", "Library book due tomorrow."));
        service.add(new SmsNotification("1234", "This recipient is invalid."));
        service.add(new SmsNotification("0557654321",
                "This is a long SMS message containing more than one hundred and sixty characters. "
                + "It should be charged for two SMS blocks because the text is deliberately made longer."));

        double total = service.sendAll();
        System.out.printf(Locale.US, "Total cost: GHS %.2f%n", total);
        service.scheduleAll("2026-10-15 09:30");
    }
}
