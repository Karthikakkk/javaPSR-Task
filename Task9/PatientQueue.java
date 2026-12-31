
import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

class PatientList {
    Node head;


    void insertAtBeginning(int data) {
        Node n = new Node(data);
        n.next = head;
        head = n;
        System.out.println("Emergency Patient Registered Successfully");
    }

    
    void insertAtEnd(int data) {
        Node n = new Node(data);

        if (head == null)
            head = n;
        else {
            Node t = head;
            while (t.next != null)
                t = t.next;
            t.next = n;
        }
        System.out.println("Patient Registered Successfully");
    }

    
    void delete(int data) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.data == data) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node t = head;
        while (t.next != null && t.next.data != data)
            t = t.next;

        if (t.next == null)
            System.out.println("Patient Not Found");
        else {
            t.next = t.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    
    void search(int data) {
        Node t = head;
        int pos = 1;

        while (t != null) {
            if (t.data == data) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + data);
                System.out.println("Queue Position: " + pos);
                return;
            }
            t = t.next;
            pos++;
        }
        System.out.println("Patient Not Found");
    }

    void display() {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node t = head;
        System.out.println("Current Patient Queue:");

        while (t != null) {
            System.out.print(t.data + " -> ");
            t = t.next;
        }
        System.out.println("NULL");
    }
}

public class PatientQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientList list = new PatientList();

        while (true) {
            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            if (ch == 6) {
                System.out.println("Thank You!");
                break;
            }

            if (ch >= 1 && ch <= 4) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();

                switch (ch) {
                    case 1: list.insertAtBeginning(id); break;
                    case 2: list.insertAtEnd(id); break;
                    case 3: list.delete(id); break;
                    case 4: list.search(id); break;
                }
            } else if (ch == 5) {
                list.display();
            } else {
                System.out.println("Invalid Choice");
            }
        }
        sc.close();
    }
}
