class Parking {

    static int calculateParkingFee(int hours) {

        int fee = 0;

        for (int i = 1; i <= hours; i++) {

            if (i <= 2) {
                fee = fee + 20;
            }
            else if (i <= 5) {
                fee = fee + 15;
            }
            else {
                fee = fee + 10;
            }
        }

        return fee;
    }

    public static void main(String[] args) {

        int hours = 7;

        int total = calculateParkingFee(hours);

        System.out.println("Parking Fee: " + total);
    }
}