
import java.util.Scanner;

class Student {

    private int rollNumber;
    private String studentName;
    private int marks;

    void setDetails(int roll, String name) {
        rollNumber = roll;
        studentName = name;
    }

    void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
        else {
            System.out.println("Invalid Marks");
        }
    }

    int getMarks() {
        return marks;
    }

    String calculateGrade() {

        if (getMarks() >= 90) {
            return "A";
        }
        else if (getMarks() >= 75) {
            return "B";
        }
        else if (getMarks() >= 60) {
            return "C";
        }
        else {
            return "Fail";
        }
    }

    void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + getMarks());
        System.out.println("Grade: " + calculateGrade());
    }
}

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        System.out.print("Enter Student Name: ");
        String name = sc.next();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        s.setDetails(roll, name);
        s.setMarks(marks);

        s.display();
    }
}
