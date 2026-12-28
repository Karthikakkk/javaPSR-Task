class Employees {
    public static void main(String[] args) {
        int a = 95;
        int b = 85;
        int c = 90;
        int total = a + b + c;
        double avg = total / 3.0;
        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
        if (a < 35 || b < 35 || c < 35) {
            System.out.println("Grade: Fail");
        }
        else if (avg >= 90) {
            System.out.println("Grade: A");
        }
        else if (avg >= 80) {
            System.out.println("Grade: B");
        }
        else if (avg >= 70) {
            System.out.println("Grade: C");
        }
        else if (avg >= 60) {
            System.out.println("Grade: D");
        }
        else {
            System.out.println("Grade: Fail");
        }
    }
}
