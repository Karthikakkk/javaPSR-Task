
class DigitalWallet {
    public static void main(String[] args) {

        int a[] = {1000, -200, 500, -300, 700};

        int deposit = 0;
        int withdraw = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] > 0) {
                deposit = deposit + a[i];
            }
            else {
                withdraw = withdraw + (-a[i]);
            }
        }

        int net = deposit - withdraw;

        System.out.println("Total Deposits: " + deposit);
        System.out.println("Total Withdrawals: " + withdraw);
        System.out.println("Net Amount: " + net);
    }
}
