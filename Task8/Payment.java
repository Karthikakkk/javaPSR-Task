
import java.util.Scanner;

class PaymentMethod {

    void processPayment(double amount) {
        System.out.println("Payment Method: Payment");
    }
}

class UPIPayment extends PaymentMethod {

    @Override
    void processPayment(double amount) {

        double charge = amount * 0.01;
        double total = amount + charge;

        System.out.println("Payment Method: UPI");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + total);
    }
}

class CardPayment extends PaymentMethod {

    @Override
    void processPayment(double amount) {

        double charge = amount * 0.02;
        double total = amount + charge;

        System.out.println("Payment Method: CARD");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + total);
    }
}

public class Payment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Payment Type: ");
        String type = sc.next();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        PaymentMethod p;

        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
        }
        else if (type.equalsIgnoreCase("CARD")) {
            p = new CardPayment();
        }
        else {
            System.out.println("Invalid Payment Type");
            return;
        }

        p.processPayment(amount);
    }
}
