//package cw.cw63;

import java.util.ArrayList;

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

    public static void printPath(int sr, int er, int sc, int ec, String s) {
        if (sr > er || sc > ec) {
            return;
        }

        if (sr == er && sc == ec) {
            System.out.println(s);
            return;
        }
        //go down
        printPath(sr + 1, er, sc, ec, s + "D");
        //go right
        printPath(sr, er, sc + 1, ec, s + "R");

    }

    public ArrayList<String> ratInMaze(int[][] maze) {

        // code here
        ArrayList<String> res = new ArrayList<>();
        int m = maze.length;
        int n = maze[0].length;
        if (maze[0][0] == 0 || maze[m - 1][n - 1] == 0) {
            return res;
        }
        findPaths(maze, 0, 0, m - 1, n - 1, "", res);
        return res;
    }

    private static void findPaths(int[][] maze, int i, int j, int m, int n, String path, ArrayList<String> res) {

        if (i > m || j > n) {
            return;
        }
        if (i == m && j == n) {
            res.add(path);
            return;
        }
        //move down
        findPaths(maze, i + 1, j, m, n, path + "D", res);
        // Move right
        findPaths(maze, i, j + 1, m, n, path + "R", res);
    }

    public static void printPath4side(int sr, int er, int sc, int ec, String s, boolean[][] isvisited) {
        // Base case: out of bounds or already visited
        if (sr < 0 || sc < 0 || sr > er || sc > ec || isvisited[sr][sc]) {
            return;
        }

        // Mark current cell as visited
        isvisited[sr][sc] = true;
        if (sr == er && sc == ec) {
            System.out.println(s);
            isvisited[sr][sc] = false;  // Unmark before returning
            return;
        }

        // Explore all four directions
        //go right
        printPath4side(sr, er, sc + 1, ec, s + "R", isvisited);
        //go down
        printPath4side(sr + 1, er, sc, ec, s + "D", isvisited);
        //go left
        printPath4side(sr, er, sc - 1, ec, s + "L", isvisited);
        //go up
        printPath4side(sr - 1, er, sc, ec, s + "U", isvisited);

        // Backtrack: unmark the cell
        isvisited[sr][sc] = false;
    }

    public static void main(String[] args) {
        //  System.out.println(ratINaMaze(1, 3, 1, 2));
        // printPath(1, 3, 1, 2, "");
        int rows = 3, cols = 2;
        boolean[][] isvisited = new boolean[rows + 1][cols + 1];
        printPath4side(1, 3, 1, 2, "", isvisited);

    }
}
