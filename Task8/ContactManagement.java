import java.util.ArrayList;
import java.util.Scanner;
class ContactManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            list.add(sc.next());
        }
        String search = sc.next();
        if (list.contains(search)) {
            System.out.println("Contact Found: " + search);
        } else {
            System.out.println("Contact Not Found: " + search);
        }
        String oldName = sc.next();
        String newName = sc.next();
        if (list.contains(oldName)) {
            list.set(list.indexOf(oldName), newName);
            System.out.println("Contact Updated Successfully");
        }
        String delete = sc.next();
        if (list.remove(delete)) {
            System.out.println("Contact Deleted Successfully");
        }
        System.out.println("Final Contacts: " + list);
    }
}
