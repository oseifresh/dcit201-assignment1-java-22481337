// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q4 - Abstraction

import java.util.Locale;

public abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
        this.recipient = recipient;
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
            return "Failed: invalid recipient for " + getChannel();
        }

        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return String.format(Locale.US, "%s | %s | %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
