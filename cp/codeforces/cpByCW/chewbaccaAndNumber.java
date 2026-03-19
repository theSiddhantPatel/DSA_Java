// package codeforces.cpByCW;

import java.util.Scanner;

public class chewbaccaAndNumber {
    public static long revert(long n) {
        long rev = 0;
        int i = 0;
        while (n > 0) {
            if (n == 9) {
                rev = rev + (n % 10) * (long) (Math.pow(10, i));
            } else if (n % 10 < 5) {
                rev = rev + (n % 10) * (long) (Math.pow(10, i));
            } else {
                rev = rev + (long) (9 - (n % 10)) * (long) Math.pow(10, i);
            }
            n = n / 10;
            i++;
        }
        return rev;
    }

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            long x = s.nextLong();
            StringBuilder sb = new StringBuilder();
            String str = String.valueOf(x);
            for (int i = 0; i < str.length(); i++) {
                int digit = str.charAt(i) - '0';
                int newDigit = digit > 4 ? 9 - digit : digit;
                if (i == 0 && newDigit == 0) {
                    sb.append(digit);
                } else
                    sb.append(newDigit);
            }
            // System.out.println(str);
            System.out.println(sb.toString());
        }

        System.out.println(revert(9819160));

    }
}