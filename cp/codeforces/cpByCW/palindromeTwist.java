import java.util.Scanner;

public class palindromeTwist {
    public static void main(String[] args) {

        try (Scanner s = new Scanner(System.in)) {
            int t = s.nextInt();
            while (t-- > 0) {
                int n = s.nextInt();
                String str = s.next();
                int i = 0;
                n--;
                int flag = 0;
                while (i < n) {
                    int diff = Math.abs(str.charAt(i) - str.charAt(n));
                    if (diff - 2 == 0 || diff == 0) {
                        i++;
                        n--;
                    } else {
                        System.out.println("NO");
                        flag = 1;
                        break;
                    }
                }
                if (flag == 0)
                    System.out.println("YES");
            }
        }
    }
}
