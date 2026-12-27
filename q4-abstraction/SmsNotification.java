// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q4 - Abstraction

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        return recipient != null && recipient.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage() == null ? 0 : getMessage().length();
        int blocks = (length + 159) / 160;
        return blocks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " for " + dateTime;
    }
}
