// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q3 - Polymorphism

import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000.0),
            new HourlyEmployee("Kojo Asare", "ST002", 20.0, 170),
            new CommissionEmployee("Esi Doe", "ST003", 3000.0, 10000.0, 0.05),
            new Intern("Yaw Owusu", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf(Locale.US, "Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "Default bonus for %s: GHS %.2f%n",
                staff[1].getName(), Payroll.calculateBonus(staff[1]));
        System.out.printf(Locale.US, "Bonus at 15%% for %s: GHS %.2f%n",
                staff[1].getName(), Payroll.calculateBonus(staff[1], 15.0));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
