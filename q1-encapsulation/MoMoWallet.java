// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q1 - Encapsulation

import java.util.Locale;

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!isValidPhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (!isFourDigits(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    private static boolean isFourDigits(String value) {
        return value != null && value.matches("\\d{4}");
    }

    private static boolean isValidPhoneNumber(String value) {
        return value != null && value.matches("0\\d{9}");
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance
                || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !isFourDigits(newPin)) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****"
                + phoneNumber.substring(phoneNumber.length() - 3);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}