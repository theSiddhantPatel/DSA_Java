import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = s.nextInt();
            }
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int num : arr) {
                map.put(num, map.getOrDefault(num, 0) + 1);
            }
            int deletions = 0;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                int x = entry.getKey();
                int count = entry.getValue();

                if (count < x) {
                    deletions += count;
                } else {
                    deletions += count - x;
                }
            }

            System.out.println(deletions);
        }

    }
}
