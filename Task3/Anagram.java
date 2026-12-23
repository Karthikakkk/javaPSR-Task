
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String a = sc.nextLine().toLowerCase().replace(" ", "");

        System.out.print("Enter second word: ");
        String b = sc.nextLine().toLowerCase().replace(" ", "");

        int count = 0;

        if (a.length() == b.length()) {

            for (int i = 0; i < a.length(); i++) {

             for (int j = 0; j < b.length(); j++) {

                    if (a.charAt(i) == b.charAt(j)) {
                        count++;
                        b = b.substring(0, j) + "#" + b.substring(j + 1);
                        break;
                    }
                }
            }
        }
        if (count == a.length()) {
            System.out.println("Both sentences are Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }
    }
}
