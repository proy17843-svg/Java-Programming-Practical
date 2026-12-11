interface PaymentMethod {
    void pay(double amount);
}

class CreditCard implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Payment: " + amount);
        System.out.println("Method: Credit Card");
        System.out.println("Payment Successful!");
    }
}

class MobileBanking implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Payment: " + amount);
        System.out.println("Method: Mobile Banking");
        System.out.println("Payment Successful!");
    }
}

public class PaymentInterfaceDemo {
    public static void main(String[] args) {

        PaymentMethod p1 = new CreditCard();
        PaymentMethod p2 = new MobileBanking();

        System.out.println("Credit Card Payment:");
        p1.pay(5000);

        System.out.println();

        System.out.println("Mobile Banking Payment:");
        p2.pay(2000);
    }
}
