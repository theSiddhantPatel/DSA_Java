
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class rasik {

    static List<Integer> change(int[] dim, List<Integer> cols, String dir) {
        int r = dim[0];
        int c = dim[1];

        int[] freq = new int[r + 1];
        for (int count : cols) {
            freq[count]++;
        }

        int[] suffixSum = new int[r + 2];
        int current = 0;
        for (int x = r; x >= 0; x--) {
            current += freq[x];
            suffixSum[x] = current;
        }

        List<Integer> newCols = new ArrayList<>();
        int newR = c;
        int newC = r;

        if (dir.equals("right")) {
            for (int col = 0; col < newC; col++) {
                newCols.add(suffixSum[col + 1]);
            }
        } else {
            for (int col = 0; col < newC; col++) {
                newCols.add(suffixSum[r - col]);
            }
        }

        dim[0] = newR;
        dim[1] = newC;
        return newCols;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] dimensions = br.readLine().split(" ");
        int m = Integer.parseInt(dimensions[0]);
        int n = Integer.parseInt(dimensions[1]);

        List<Integer> colCnt = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            colCnt.add(0);
        }

        for (int i = 0; i < m; i++) {
            String line = br.readLine();
            if (line == null) {
                break;
            }

            StringBuilder cleanLine = new StringBuilder();
            for (char ch : line.toCharArray()) {
                if (ch != ' ') {
                    cleanLine.append(ch);
                }
            }

            for (int j = 0; j < n && j < cleanLine.length(); j++) {
                if (cleanLine.charAt(j) == '*') {
                    colCnt.set(j, colCnt.get(j) + 1);
                }
            }
        }

        int[] arr = {m, n};

        int k = Integer.parseInt(br.readLine().trim());

        for (int i = 0; i < k; i++) {
            String direction = br.readLine().trim();
            colCnt = change(arr, colCnt, direction);
        }

        m = arr[0];
        n = arr[1];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = (i >= m - colCnt.get(j)) ? '*' : '.';
                if (j > 0) {
                    System.out.print(" ");
                }
                System.out.print(ch);
            }
            System.out.println();
        }

        br.close();
    }
}
