// Name: Osei Mensah Bonsu
// Student ID: 22481337
// Question: Q1 - Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0557654321", "4321");

        System.out.println("Valid deposit: " + ama.deposit(1500.0));
        System.out.println("Invalid deposit: " + ama.deposit(-200.0));
        System.out.println("Wrong-PIN withdrawal: " + ama.withdraw(100.0, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(300.0, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 200.0, "1234"));
        System.out.println("Withdrawal above balance: " + ama.withdraw(2000.0, "1234"));
        ama.deposit(4000.0);
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(4600.0, "1234"));
        System.out.println("Valid PIN change: " + ama.changePin("1234", "2468"));
        System.out.println("Withdrawal after PIN change: " + ama.withdraw(50.0, "2468"));

        try {
            new MoMoWallet("Invalid User", "123456789", "1234");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid phone caught: " + error.getMessage());
        }

        System.out.println(ama);
        System.out.println(kojo);
    }
}
