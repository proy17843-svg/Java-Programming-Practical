import java.util.Scanner;

public class PaymentSystem {
    void payByCash(double amount) {
        System.out.println("Paid by Cash: " + amount);
    }

    void payByCard(double amount) {
        System.out.println("Paid by Card: " + amount);
    }
    void payByMobileBanking(double amount) {
        System.out.println("Paid by Mobile Banking: " + amount);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PaymentSystem p = new PaymentSystem();
        System.out.println("1. Cash");
        System.out.println("2. Card");
        System.out.println("3. Mobile Banking");
        System.out.print("Enter payment choice: ");
        int choice = sc.nextInt();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else {
            switch (choice) {
                case 1:
                    p.payByCash(amount);
                    break;
                case 2:
                    p.payByCard(amount);
                    break;

                case 3:
                    p.payByMobileBanking(amount);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
