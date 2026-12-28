
import java.util.Scanner;

class LoanPayment {

    static int calculateTotal(int payment, int months) {

        if (months == 0) {
            return 0;
        }

        return payment + calculateTotal(payment, months - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter monthly payment:");
        int payment = sc.nextInt();

        System.out.println("Enter number of months:");
        int months = sc.nextInt();

        int total = calculateTotal(payment, months);

        System.out.println("Total Payment: " + total);
    }
}
