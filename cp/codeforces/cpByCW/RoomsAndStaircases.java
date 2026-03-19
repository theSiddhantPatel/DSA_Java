import java.util.Scanner;

public class RoomsAndStaircases {
    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int t = s.nextInt();
            while (t-- > 0) {
                int n = s.nextInt();
                String str = s.next();

                int maxDistance = n;

                for (int i = 0; i < n; i++) {
                    if (str.charAt(i) == '1') {
                        maxDistance = Math.max(maxDistance, (i + 1) * 2);
                        maxDistance = Math.max(maxDistance, (n - i) * 2);
                    }
                }

                System.out.println(maxDistance);
            }
        }
    }
}