// Name: [Your Full Name]
// Student ID: 22481337
// Question: Q2 - Inheritance

import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 10.0, "Circle to Madina"),
            new Taxi("GT-2001-20", 8.0, true),
            new IntercityBus("AS-3002-22", 48, 30.0, "Metro Express"),
            new VipBus("WR-4003-23", 36, 50.0, "Royal Coaches", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf(Locale.US, "%s | Fare: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20.0));
        }
    }
}
