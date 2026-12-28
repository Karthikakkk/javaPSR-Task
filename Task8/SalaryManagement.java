

import java.util.Scanner;

class Employee {

    private int empId;
    private String empName;
    private double basicSalary;
    private double bonus;

    void acceptDetails(int id, String name, double salary, double b) {
        empId = id;
        empName = name;
        basicSalary = salary;
        bonus = b;
    }

    double calculateSalary() {
        return basicSalary + bonus;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee e = new Employee();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Employee Name: ");
        String name = sc.next();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();

        e.acceptDetails(id, name, salary, bonus);

        e.display();
    }
}
