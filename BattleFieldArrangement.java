
import java.util.Scanner;

public class BattleFieldArrangement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {

            if (a[i] % 2 != 0) {

                for (int j = i + 1; j < n; j++) {

                    if (a[j] % 2 == 0) {

                        int temp = a[i];
                        a[i] = a[j];
                        a[j] = temp;

                        break;
                    }
                }
            }
        }

        System.out.print("Battle Field Arrangement:");

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
