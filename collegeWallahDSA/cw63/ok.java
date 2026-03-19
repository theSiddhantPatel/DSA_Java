package collegeWallahDSA.cw63;

import java.io.*;
import java.util.*;

public class ok {

    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int N = s.nextInt();
            int K = s.nextInt();
            String S = s.next();

            long firstScore = 0;
            char ch = 0;
            int runStart = 0;
            boolean hasFixed = false;

            for (int i = 0; i <= N; i++) {
                if (i < N && S.charAt(i) != 'I') {
                    if (!hasFixed) {
                        ch = S.charAt(i);
                        hasFixed = true;
                    } else if (S.charAt(i) != ch) {

                        int runLen = i - runStart;
                        firstScore += runLen - 1;
                        runStart = i;
                        ch = S.charAt(i);
                        hasFixed = true;
                    }
                } else if (i == N || S.charAt(i) == 'I') {
                    continue;
                }
            }
            int runLen = N - runStart;
            firstScore += runLen - 1;
            int lastScore = 0;
            char first = S.charAt(0);
            char last = S.charAt(N - 1);
            if (first == 'I' || last == 'I' || first == last) {
                lastScore = 1;
            }
            long total = K * firstScore + (K - 1) * lastScore;
            sb.append(total).append("\n");
        }
        System.out.print(sb);
    }
}
