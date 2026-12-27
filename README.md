# DCIT 201 Assignment 1 - Java

- **Full Name:** [Replace with your full name]
- **Student ID:** 22481337
- **Public Repository:** https://github.com/[replace-with-github-username]/dcit201-assignment1-java-22481337

## How to Run

Open a terminal in the repository root.

### Question 1

```powershell
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2

```powershell
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3

```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4

```powershell
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1 Output

```text
Valid deposit: true
Invalid deposit: false
Wrong-PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Withdrawal above balance: false
Withdrawal breaking daily limit: false
Valid PIN change: true
Withdrawal after PIN change: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 4950.00
Kojo Asare (055****321): GHS 200.00
```

The class has no `setBalance()` because changing a balance outside the class could bypass deposits, withdrawals, transfer rules and the daily limit. It has no `getPin()` because exposing the PIN would let other code read or use sensitive authentication data directly.

If `balance` were public, any code could assign any value to it, including a negative or unrealistic balance, without checking the owner's PIN or updating `withdrawnToday` and `transactionCount`. This could break wallet rules and create inconsistent financial records.

## Question 2 Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle to Madina | Fare: GHS 26.00
Reg: GT-2001-20 | Capacity: 4 | A/C: Yes | Fare: GHS 45.60
Reg: AS-3002-22 | Capacity: 48 | Company: Metro Express | Fare: GHS 60.00
Reg: WR-4003-23 | Capacity: 36 | Company: Royal Coaches | Wi-Fi: Yes | Fare: GHS 120.00
```

Class hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
├── IntercityBus
│   └── VipBus
```

If `getRegistrationNumber()` is overridden in `Taxi`, the compiler reports an error similar to:

```text
Taxi.java:...: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  public String getRegistrationNumber() { ... }
                ^
  overridden method is final
```

The method is declared `public final` in `Vehicle`, so a subclass cannot change or override it. This protects one shared implementation of registration-number access.

## Question 3 Output

```text
ST001 | Ama Mensah | Salaried | GHS 5000.00
ST002 | Kojo Asare | Hourly | GHS 3500.00
ST003 | Esi Doe | Commission | GHS 3500.00
ST004 | Yaw Owusu | Intern | GHS 1200.00
```

Compile-time polymorphism is shown by method overloading in `Payroll`: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` both use the same method name with different parameter lists. Compile-time polymorphism is also shown because code stores and calls every subclass through the `Employee` reference type.

Run-time polymorphism is shown when `calculatePay()` and `getRole()` are overridden in subclasses. Calling these methods through an `Employee` reference selects the implementation belonging to the actual object. Therefore `toString()` prints the correct role and pay even though the array is declared `Employee[]`.

## Question 4 Output

```text
SMS | 0241234567 | Please attend the faculty meet... | Cost: GHS 0.05
Email | student@ug.edu.gh | Your result is available. | Cost: GHS 0.00
Push | tok_device123 | Library book due tomorrow. | Cost: GHS 0.00
Failed: invalid recipient for SMS
SMS | 0557654321 | This is a long SMS message con... | Cost: GHS 0.10
Total cost: GHS 0.15
Scheduled SMS to 0241234567 for 2026-10-15 09:30
Scheduled Email to student@ug.edu.gh for 2026-10-15 09:30
Scheduled SMS to 0557654321 for 2026-10-15 09:30
```

Attempting `new Notification(...)` in `main` would produce a compiler error similar to:

```text
NotificationTest.java:...: error: Notification is abstract; cannot be instantiated
        Notification notification = new Notification("...", "...");
                                     ^
```

`Notification` is abstract because it represents a general notification and leaves channel-specific recipient validation and cost rules to subclasses. It also contains shared fields and sending behavior. `Schedulable` is an interface because scheduling is a capability that only SMS and email implement; it declares a required contract without defining notification state or shared implementation.

## AI Use Statement

AI assistance was used to help implement and verify this assignment by generating the Java reference implementation and checking its structure against the assignment requirements.