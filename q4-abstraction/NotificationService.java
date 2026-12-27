// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q4 - Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {
        double total = 0.0;
        for (Notification notification : notifications) {
            System.out.println(notification.send());
            if (notification.isValidRecipient()) {
                total += notification.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {
                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}
