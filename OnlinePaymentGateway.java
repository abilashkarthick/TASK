import java.util.Scanner;

class Payment {
    public void processPayment(double amount) {
        System.out.println("Processing payment: " + amount);
    }
}

class UPIPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        double charge = amount * 0.01;
        double total = amount + charge;
        System.out.println("Payment Method: UPI");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + total);
    }
}

class CardPayment extends Payment {
    @Override
    public void processPayment(double amount) {
        double charge = amount * 0.02;
        double total = amount + charge;
        System.out.println("Payment Method: CARD");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + total);
    }
}

public class OnlinePaymentGateway {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next().trim();
        double amount = sc.nextDouble();

        Payment payment = type.equalsIgnoreCase("CARD")
                ? new CardPayment()
                : new UPIPayment();

        payment.processPayment(amount);
        sc.close();
    }
}
