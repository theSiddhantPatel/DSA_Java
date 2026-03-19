package cw22;
//https://leetcode.com/problems/spiral-matrix-ii/description/

public class spiralMatix2 {

    public int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int topRow = 0, bottomRow = n - 1, leftCol = 0, rightCol = n - 1;
        int total = n * n;
        int element = 1;
        while (element <= total) {

            for (int i = leftCol; i <= rightCol; i++) {
                matrix[topRow][i] = element++;
                // element++;
            }
            topRow++;

            for (int i = topRow; i <= bottomRow; i++) {
                matrix[i][rightCol] = element++;
                // element++;
            }
            rightCol--;

            for (int i = rightCol; i >= leftCol; i--) {
                matrix[bottomRow][i] = element++;
                // element++;
            }
            bottomRow--;

            for (int i = bottomRow; i >= topRow; i--) {
                matrix[i][leftCol] = element++;
                // element++;
            }
            leftCol++;
        }
        return matrix;
    }

}
