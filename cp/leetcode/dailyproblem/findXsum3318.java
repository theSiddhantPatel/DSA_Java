
import java.util.Scanner;

public class findXsum3318 {

    public int[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        int ans[] = new int[n - k + 1];
        for (int i = 0; i < k && k < n; i++) {

        }
        return nums;
    }

    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            String str = s.nextLine();
            int i = 0;
            while (str.charAt(i) == '0' && i < n) {
                i++;
            }
            System.out.println(i);
        }

    }
}
