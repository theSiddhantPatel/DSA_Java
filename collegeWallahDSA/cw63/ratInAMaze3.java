
public class ratInAMaze3 {
//2 direction

    public static void print(int sr, int er, int sc, int ec, String s, int[][] maze) {
        if (sr > er || sc > ec) {
            return;
        }
        if (sr == er && sc == ec) {
            System.out.println(s);
            return;
        }
        if (maze[sr][sc] == 0) {
            return;
        }
        //goRight
        print(sr, er, sc + 1, ec, s + "R", maze);
        //goDown
        print(sr + 1, er, sc, ec, s + "D", maze);
    }

    //4 direction
    public static void main(String[] args) {
        int[][] maze
                = {{1, 0, 1, 1, 1, 1},
                {1, 1, 1, 1, 0, 1},
                {0, 1, 1, 1, 1, 1},
                {0, 0, 1, 0, 1, 1}};
        print(0, 3, 0, 5, "", maze);

    }
}
