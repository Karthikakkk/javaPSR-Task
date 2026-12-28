
import java.util.Scanner;
import java.util.ArrayList;

class StudentAttendance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();

        System.out.print("Student Count: ");
        int num = sc.nextInt();

        System.out.print("Roll Numbers: ");

        for (int i = 0; i < num; i++) {
            list.add(sc.next());
        }

        System.out.print("New Student: ");
        String add = sc.next();

        list.add(add);
        System.out.println("Student Added: " + add);

        System.out.print("Remove Student: ");
        String remove = sc.next();

        boolean found = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(remove)) {
                list.remove(i);
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Student Removed: " + remove);
        } else {
            System.out.println("Student " + remove + " Not Found");
        }

        System.out.print("Search Student: ");
        String search = sc.next();

        if (list.contains(search)) {
            System.out.println("Student " + search + " is Present");
        } else {
            System.out.println("Student " + search + " is Absent");
        }

        System.out.println("Final Attendance: " + list);

        sc.close();
    }
}
