
import java.util.Scanner;

class Employee {

    int empId;
    String empName;
    double basicSalary;

    Employee(int id, String name, double salary) {
        empId = id;
        empName = name;
        basicSalary = salary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {

    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}

class Manager extends Employee {

    Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.40);
    }
}

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Type: ");
        String type = sc.next();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Employee Name: ");
        String name = sc.next();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        Employee e;

        if (type.equalsIgnoreCase("Developer")) {
            e = new Developer(id, name, salary);
        }
        else {
            e = new Manager(id, name, salary);
        }

        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " + e.calculateSalary());
    }
}
