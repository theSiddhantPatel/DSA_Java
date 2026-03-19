// package leetcode.dailyproblem;

public class array3228 {

    public int maxOperations(String s) {
        int n = s.length();
        int ops = 0;
        int count1 = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                count1++;
            } else {
                ops += count1;
                while (i < n && s.charAt(i) == '0') {
                    i++;
                }
                i--;

            }
        }
        return ops;
    }

    public static void main(String[] args) {
        array3228 x = new array3228();
        System.out.println(x.maxOperations("1001101"));
    }
}
