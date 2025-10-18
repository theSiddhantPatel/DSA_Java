package codeforces.contest.div2;

import java.util.Scanner;

public class round183 {
    //q1

    // public static void main(String[] args) {
    //     Scanner s = new Scanner(System.in);
    //     int t = s.nextInt();
    //     while (t-- > 0) {
    //         int n = s.nextInt();
    //         if (n % 3 > 0) {
    //             System.out.println(3 - n % 3);
    //         } else {
    //             System.out.println(0);
    //         }
    //     }
    // }
    //q2
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            int k = s.nextInt();
            String str = s.next();
            int ans = 0;
            for (int i = 0; i < n; i++) {
                if (str.charAt(i) == 'a') {
                    ans++;
                } else {
                    ans--;
                }
            }
            if (ans == 0) {
                System.out.println(0);
                continue;
            }
            int minLen = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                int diff = 0;
                for (int j = i; j < n; j++) {
                    if (str.charAt(j) == 'a') {
                        diff++;
                    } else {
                        diff--;
                    }
                    if (diff == ans) {
                        int len = j - i + 1;
                        if (len < minLen) {
                            minLen = len;
                        }
                    }
                }
            }
            System.out.println(minLen == Integer.MAX_VALUE ? -1 : minLen);
        }

    }

}
