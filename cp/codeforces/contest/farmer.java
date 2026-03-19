
import java.util.Scanner;

public class farmer {

    //  public static void main(String[] args) {
    //     Scanner s = new Scanner(System.in);
    //     int t = s.nextInt();
    //     while (t-- > 0) {
    //         int n = s.nextInt();
    //         if (n % 2 != 0) {
    //             System.out.println(0);
    //         } else {
    //             System.out.println(n / 4 + 1);
    //         }
    //     }
    // }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = s.nextInt();
            }
            int minVal;
            if (arr[0] == -1 || arr[n - 1] == -1) {
                minVal = 0;
            } else {
                minVal = Math.abs(arr[n - 1] - arr[0]);
            }
            int[] result = arr.clone();
            if (result[0] == -1 && result[n - 1] == -1) {
                result[0] = 0;
                result[n - 1] = 0;
            } else if (result[0] == -1) {
                result[0] = result[n - 1];
            } else if (result[n - 1] == -1) {
                result[n - 1] = result[0];
            }
            for (int i = 0; i < n; i++) {
                if (result[i] == -1) {
                    result[i] = 0;
                }
            }
            System.out.println(minVal);
            for (int i = 0; i < n; i++) {
                System.out.print(result[i]);
                if (i < n - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }
}
