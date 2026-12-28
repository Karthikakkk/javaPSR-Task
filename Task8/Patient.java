
import java.util.Scanner;
import java.util.ArrayList;

class Patient {

    private String id;
    private String name;
    private int age;

    Patient(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    String getId() {
        return id;
    }

    void setAge(int age) {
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

        System.out.print("Enter Patient Count: ");
        int num = sc.nextInt();

        // Add Patient
        for (int i = 0; i < num; i++) {

            System.out.print("Enter Patient ID: ");
            String id = sc.next();

            System.out.print("Enter Patient Name: ");
            String name = sc.next();

            System.out.print("Enter Patient Age: ");
            int age = sc.nextInt();

            list.add(new Patient(id, name, age));
        }

        // Search Patient
        System.out.print("Enter Search ID: ");
        String search = sc.next();

        boolean found = false;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).getId().equals(search)) {
                System.out.print("Patient Found: ");
                list.get(i).display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found: " + search);
        }

        // Update Age
        System.out.print("Enter Update Patient ID: ");
        String update = sc.next();

        System.out.print("Enter New Age: ");
        int newAge = sc.nextInt();

        found = false;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).getId().equals(update)) {
                list.get(i).setAge(newAge);
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Patient Age Updated Successfully");
        } else {
            System.out.println("Patient Not Found: " + update);
        }

        // Remove Patient
        System.out.print("Enter Remove Patient ID: ");
        String remove = sc.next();

        found = false;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).getId().equals(remove)) {
                list.remove(i);
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Patient Removed Successfully");
        } else {
            System.out.println("Patient Not Found: " + remove);
        }

        // Display
        System.out.println("Final Patient List:");

        for (int i = 0; i < list.size(); i++) {
            list.get(i).display();
        }

        sc.close();
    }
}
