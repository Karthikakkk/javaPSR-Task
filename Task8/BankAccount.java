
import java.util.Scanner;

class BankAccount {

    private int accountNumber;
    private String accountHolder;
    private double balance;

    void setDetails(int number, String name, double amount) {
        accountNumber = number;
        accountHolder = name;
        balance = amount;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful");
        }
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance");
        }
        else if (amount > 0) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        }
    }

    double getBalance() {
        return balance;
    }

    void displayDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Final Balance: " + getBalance());
    }
}

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount b = new BankAccount();

        System.out.print("Enter Account Number: ");
        int number = sc.nextInt();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.next();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter Deposit Amount: ");
        double deposit = sc.nextDouble();

        System.out.print("Enter Withdrawal Amount: ");
        double withdraw = sc.nextDouble();

        b.setDetails(number, name, balance);

        b.deposit(deposit);
        b.withdraw(withdraw);

        b.displayDetails();
    }
}
