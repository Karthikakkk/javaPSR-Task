
class Armstrong {

    static boolean isArmstrong(int number) {

        int temp = number;
        int sum = 0;
        int count = 0;

        int n = number;

        while (n > 0) {
            count++;
            n = n / 10;
        }

        n = number;

        while (n > 0) {
            int digit = n % 10;

            int power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }

            sum = sum + power;
            n = n / 10;
        }

        return sum == temp;
    }

    public static void main(String[] args) {

        int number = 153;

        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong Number");
        }
        else {
            System.out.println(number + " is Not an Armstrong Number");
        }
    }
}
