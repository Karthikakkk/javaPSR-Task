
import java.util.Scanner;

class Metro {

    static double calculateFare(int age, int distance, int peak) {

        double fare = distance * 10;

        if (age < 12) {
            fare = fare - (fare * 0.50);
        }
        else if (age >= 60) {
            fare = fare - (fare * 0.30);
        }

        if (peak == 1) {
            fare = fare + (fare * 0.10);
        }

        return fare;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of passengers: ");
        int n = sc.nextInt();

        int discountCount = 0;
        double total = 0;

        for (int i = 1; i <= n; i++) {

            System.out.println("Passenger " + i);

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter distance: ");
            int distance = sc.nextInt();

            System.out.print("Enter peak (1 or 0): ");
            int peak = sc.nextInt();

            double fare = calculateFare(age, distance, peak);

            total = total + fare;

            if (age < 12 || age >= 60) {
                discountCount++;
            }
        }

        System.out.printf("Total Fare: %.2f%n", total);
        System.out.println("Discount Count: " + discountCount);

        sc.close();
    }
}
