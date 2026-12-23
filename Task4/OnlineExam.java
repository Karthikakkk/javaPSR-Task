import java.util.Scanner;
class Student {
    String studentName;
    String examName;
    int examFees;
    int noOfSubjects;
    boolean lateRegistration;
    int totalFees;
}
public class OnlineExam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        Student[] s = new Student[n];
        for (int i = 0; i < n; i++) {
            s[i] = new Student();
            sc.nextLine();
            System.out.print("Enter Student Name: ");
            s[i].studentName = sc.nextLine();
            System.out.print("Enter Exam Name: ");
            s[i].examName = sc.nextLine();
            System.out.print("Enter Exam Fees: ");
            s[i].examFees = sc.nextInt();
            System.out.print("Enter Number of Subjects: ");
            s[i].noOfSubjects = sc.nextInt();
            System.out.print("Late Registration (true/false): ");
            s[i].lateRegistration = sc.nextBoolean();
            s[i].totalFees = s[i].examFees * s[i].noOfSubjects;
            if (s[i].lateRegistration == true) {
                s[i].totalFees = s[i].totalFees + 200;
            }
            System.out.println("Total Exam Fees: " + s[i].totalFees);
        }
        Student max = s[0];
        for (int i = 1; i < n; i++) {
            if (s[i].totalFees > max.totalFees) {
                max = s[i];
            }
        }
        System.out.println("\nHighest Fees Student");
        System.out.println("Student Name: " + max.studentName);
        System.out.println("Exam Name: " + max.examName);
        System.out.println("Total Fees: " + max.totalFees);
        sc.close();
    }
}