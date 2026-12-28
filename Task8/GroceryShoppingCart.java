
import java.util.ArrayList;
import java.util.Scanner;

public class GroceryShoppingCart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> prices = new ArrayList<>();

        System.out.print("Enter Number of Products: ");
        int n = sc.nextInt();

        System.out.println("Enter Product Prices:");

        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();
            prices.add(price);
        }

        int total = 0;
        int highest = prices.get(0);
        int lowest = prices.get(0);

        for (int i = 0; i < prices.size(); i++) {

            int price = prices.get(i);

            total = total + price;

            if (price > highest) {
                highest = price;
            }

            if (price < lowest) {
                lowest = price;
            }
        }

        System.out.println("Product Prices: " + prices);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + highest);
        System.out.println("Lowest Price: " + lowest);
    }
}
