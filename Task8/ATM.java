
class ATM {
    public static void main(String[] args) {

        int balance = 5000;
        int amount = 5500;

        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount");
        }
        else if (amount % 100 != 0) {
            System.out.println("Amount must be divisible by 100");
        }
        else if (amount > balance) {
            System.out.println("Insufficient Balance");
        }
        else {
            balance = balance - amount;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
    }
}
