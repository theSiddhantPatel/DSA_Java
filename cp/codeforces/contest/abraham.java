package codeforces.contest;

import java.util.Scanner;

class abraham {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int n = s.nextInt();
            int k = s.nextInt();
            int max = n * n;
            if (k + 1 == max) {
                System.out.println("NO");

            } else {
                System.out.println("YES");
                if (n == 2 && k == 1) {
                    System.out.println("UD");
                    System.out.println("RU");
                    continue;
                }
                int[] rowValues = new int[n];
                long remaining = k;
                for (int i = 0; i < n; i++) {
                    int remainingRows = n - i - 1;
                    int candidate = (int) Math.min(n, remaining);
                    while (candidate >= 0
                            && (candidate == n - 1
                            || (remaining - candidate == (long) remainingRows * n - 1))) {
                        candidate--;
                    }
                    if (candidate < 0) {
                        candidate = 0;
                    }
                    rowValues[i] = candidate;
                    remaining -= candidate;
                }
                for (int i = 0; i < n; i++) {
                    int value = rowValues[i];
                    StringBuilder rowBuilder = new StringBuilder();
                    for (int j = 0; j < n; j++) {
                        if (j == value) {
                            rowBuilder.append('R');
                        } else {
                            rowBuilder.append('L');
                        }
                    }
                    System.out.println(rowBuilder.toString());
                }
            }
        }

    }
}
