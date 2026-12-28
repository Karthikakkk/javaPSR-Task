
import java.util.ArrayList;
import java.util.Scanner;

public class ContactManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> contacts = new ArrayList<>();

        System.out.print("Enter Number of Contacts: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Contact Name: ");
            String name = sc.next();
            contacts.add(name);
        }

        System.out.print("Enter Contact to Search: ");
        String search = sc.next();

        if (contacts.contains(search)) {
            System.out.println("Contact Found: " + search);
        }
        else {
            System.out.println("Contact Not Found: " + search);
        }

        System.out.print("Enter Old Contact Name: ");
        String oldName = sc.next();

        System.out.print("Enter New Contact Name: ");
        String newName = sc.next();

        if (contacts.contains(oldName)) {
            int index = contacts.indexOf(oldName);
            contacts.set(index, newName);
            System.out.println("Contact Updated Successfully");
        }
        else {
            System.out.println("Contact Not Found: " + oldName);
        }

        System.out.print("Enter Contact to Delete: ");
        String delete = sc.next();

        if (contacts.remove(delete)) {
            System.out.println("Contact Deleted Successfully");
        }
        else {
            System.out.println("Contact Not Found: " + delete);
        }

        System.out.println("Final Contacts: " + contacts);
    }
}
