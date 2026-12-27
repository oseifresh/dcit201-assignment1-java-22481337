// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q3 - Polymorphism

import java.util.Locale;

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return String.format(Locale.US, "%s worked %d hours.",
                    hourly.getName(), hourly.getHoursWorked());
        }
        if (e instanceof CommissionEmployee commission) {
            return String.format(Locale.US, "%s sold GHS %.2f.",
                    commission.getName(), commission.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount.";
    }
}
