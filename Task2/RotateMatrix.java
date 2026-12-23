
public class RotateMatrix {
    public static void main(String[] args) {

        int a[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = 3;

        System.out.println("Rotated Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                System.out.print(a[n - 1 - j][i] + " ");
            }
            System.out.println();
        }
    }
}
