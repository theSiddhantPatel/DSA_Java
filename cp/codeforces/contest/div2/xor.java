package codeforces.contest.div2;

import java.util.*;

public class xor {

    static int revBits(int x) {
        int rev = 0;
        int bits = 32 - Integer.numberOfLeadingZeros(x);
        for (int i = 0; i < bits; i++) {
            if ((x & (1 << i)) != 0) {
                rev |= (1 << (bits - 1 - i));
            }
        }
        return rev;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();

        Set<Integer> ans = new HashSet<>();
        for (int x = 1; x < (1 << 15); x++) {
            int rev = revBits(x);
            int xor = x ^ rev;
            ans.add(xor);
        }

        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = s.nextInt();
            if (ans.contains(n)) {
                sb.append("YES\n");
            } else {
                sb.append("NO\n");
            }
        }
        System.out.print(sb);
    }

}
