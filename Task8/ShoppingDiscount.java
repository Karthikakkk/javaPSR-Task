
class ShoppingDiscount {
    public static void main(String[] args) {

        int amount = 6000;
        boolean premium = true;

        int discount;

        if (amount < 1000) {
            discount = 0;
        }
        else if (amount < 5000) {
            discount = 10;
        }
        else if (amount < 10000) {
            discount = 20;
        }
        else {
            discount = 30;
        }

        double total = amount - (amount * discount / 100);

        if (premium) {
            total = total - (total * 5 / 100);
        }

        System.out.println("Purchase Amount: " + amount);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Premium Discount: " + (premium ? 5 : 0) + "%");
        System.out.println("Final Amount: " + (int)total);
    }
}
