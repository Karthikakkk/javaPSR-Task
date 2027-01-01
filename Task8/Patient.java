import java.util.ArrayList;
import java.util.Scanner;
class Patient {
    String id;
    String name;
    int age;
    Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println(id + " " + name + " " + age);
    }
}
class Hospital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> list = new ArrayList<>();
        System.out.print("Patient Count: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Patient ID: ");
            String id = sc.next();
            System.out.print("Patient Name: ");
            String name = sc.next();
            System.out.print("Patient Age: ");
            int age = sc.nextInt();
            list.add(new Patient(id, name, age));
        }
        System.out.print("Search Patient ID: ");
        String search = sc.next();
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id.equals(search)) {
                System.out.print("Patient Found: ");
                list.get(i).display();
                found = true;
            }
        }
        if (found == false) {
            System.out.println("Patient Not Found");
        }
        System.out.print("Update Patient ID: ");
        String update = sc.next();
        System.out.print("New Age: ");
        int newAge = sc.nextInt();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id.equals(update)) {
                list.get(i).age = newAge;
                System.out.println("Patient Updated Successfully");
            }
        }
        System.out.print("Remove Patient ID: ");
        String remove = sc.next();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id.equals(remove)) {
                list.remove(i);
                System.out.println("Patient Removed Successfully");
                break;
            }
        }
        System.out.println("Final Patient List:");
        for (int i = 0; i < list.size(); i++) {
            list.get(i).display();
        }
        sc.close();
    }
}
