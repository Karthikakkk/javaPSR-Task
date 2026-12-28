
class Delivery {

    static int calculateDeliveryCharge(int distance) {

        int charge = 0;

        for (int i = 1; i <= distance; i++) {

            if (i <= 3) {
                charge = charge + 20;
            }
            else if (i <= 7) {
                charge = charge + 15;
            }
            else {
                charge = charge + 10;
            }
        }

        return charge;
    }

    public static void main(String[] args) {

        int distance = 10;

        int total = calculateDeliveryCharge(distance);

        System.out.println("Delivery Charge: " + total);
    }
}
