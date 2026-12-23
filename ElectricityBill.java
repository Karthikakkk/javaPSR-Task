public class ElectricityBill {
    public static void main(String[] args) {
        int previousReading = 1200;
        int currentReading = 1500;
        int units;
        double bill = 0;
        if (currentReading <= previousReading) {
            System.out.println("Invalid Meter Reading");
            } else {
            units = currentReading - previousReading;
            switch (units <= 100 ? 1 :
                    units <= 200 ? 2 :
                    units <= 400 ? 3 :
                    units <= 500 ? 4 : 5) {
                case 1:
                    bill = units * 0;
                    break;
                case 2:
                    bill = units * 2.25;
                    break;
                case 3:
                    bill = units * 4.50;
                    break;
                case 4:
                    bill = units * 6.00;
                    break;
                case 5:
                    bill = units * 8.00;
                    break;
                default:
                    System.out.println("Invalid Units");
            }
            System.out.println("Previous Reading: " + previousReading);
            System.out.println("Current Reading: " + currentReading);
            System.out.println("Total Consumed Units: " + units);
            System.out.println("Electricity Bill: Rs." + bill);
        }
    }
}
