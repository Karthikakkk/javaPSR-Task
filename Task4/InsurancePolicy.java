
import java.util.Scanner;
class Policy {
    String name, no;
    double premium;
    int year;
    Policy(String n, String p, double a, int y) {
        name = n;
        no = p;
        premium = a;
        year = y;
    }
    double calculate() {
        return premium * year;
    }
}
public class InsurancePolicy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Members: ");
        int n = sc.nextInt();
        Policy[] p = new Policy[n];
        double total = 0, max = -1, min = Double.MAX_VALUE;
        int maxIndex = -1, minIndex = -1, count = 0;
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Policy No: ");
            String no = sc.nextLine();
            System.out.print("Premium: ");
            double premium = sc.nextDouble();
            System.out.print("Year: ");
            int year = sc.nextInt();
            if (year <= 0) {
                System.out.println("Should not consider");
                continue;
            }
            p[i] = new Policy(name, no, premium, year);
            double a = p[i].calculate();
            total += a;
            count++;
            if (a > max) {
                max = a;
                maxIndex = i;
            }
            if (a < min) {
                min = a;
                minIndex = i;
            }
        }
        System.out.println("Total Members: " + count);
        System.out.println("Total Premium: " + total);
        if (maxIndex != -1) {
            System.out.println("Maximum: " + p[maxIndex].name + " " + max);
            System.out.println("Minimum: " + p[minIndex].name + " " + min);
        }
        sc.close();
    }
}