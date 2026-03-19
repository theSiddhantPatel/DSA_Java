import java.io.*;
import java.util.*;

public class maxNeighborhood {

    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        public FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        char nextChar() {
            return next().charAt(0);
        }

        String nextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
    }

    public static void main(String[] args) {
        FastReader fr = new FastReader();
        int t = fr.nextInt();
        while (t-- > 0) {
            int n = fr.nextInt();
            int[] b = new int[n];
            for (int i = 0; i < n; i++) {
                b[i] = fr.nextInt();
            }
        }
    }
    // public static void main(String[] args) {
    // FastReader fr = new FastReader();
    // int t = fr.nextInt();
    // while (t-- > 0) {

    // int n = fr.nextInt();
    // if (n == 1)
    // System.out.println(1);
    // else if (n == 2)
    // System.out.println(9);
    // else {

    // int res1 = (n * n - 1 - n) * 5;
    // int res2 = (n * n - 1) * 3 + (n * n - n - 1);
    // int res = Math.max(res1, res2);
    // System.out.println(res);
    // }

    // }
    // }

}
