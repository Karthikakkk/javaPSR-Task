import java.util.Scanner;
class EmployeeSalarySystem {
    int empId;
    String empName;
    double basicSalary;
    double calculateSalary() {
        return basicSalary;
    }
}
class Developer extends EmployeeSalarySystem {
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}
class Manager extends EmployeeSalarySystem {
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.40);
    }
}
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double salary = sc.nextDouble();
        EmployeeSalarySystem e;
        if (type.equalsIgnoreCase("Developer")) {
            e = new Developer();
        }
        else {
            e = new Manager();
        }
        e.empId = id;
        e.empName = name;
        e.basicSalary = salary;
        System.out.println("Employee Name: " + e.empName);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " + e.calculateSalary());
    }
}
