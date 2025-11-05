package cw.cw63;

public class backtracking {

    public static int ratINaMaze(int sr, int er, int sc, int ec) {
        if (sr > er || sc > ec) {
            return 0;
        }
        if (sr == er || sc == ec) {
            return 1;
        }
        int rightWays = ratINaMaze(sr, er, sc + 1, ec);
        int downWays = ratINaMaze(sr + 1, er, sc, ec);
        return rightWays + downWays;
    }

    public static void main(String[] args) {
        System.out.println(ratINaMaze(1, 3, 1, 2));

    }
}
