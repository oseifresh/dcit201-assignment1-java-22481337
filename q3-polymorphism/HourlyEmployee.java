// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q3 - Polymorphism

public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final int hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        int regularHours = Math.min(hoursWorked, 160);
        int overtimeHours = Math.max(hoursWorked - 160, 0);
        return regularHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
