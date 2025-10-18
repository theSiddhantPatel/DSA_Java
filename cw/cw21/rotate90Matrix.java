package cw21;

import java.util.Scanner;

public class rotate90Matrix {
    public static int[][] matrixRotate(int[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;
        int[][] matrix2 = new int[c][r];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix2[i][j] = matrix[c - j - 1][i];
                /*
                 * for inplace
                 * int temp = matrix[c - j - 1][i];
                 * matrix[c - j - 1][i] = matrix[i][j];
                 * matrix[i][j] = temp;
                 */
            }
        }
        return matrix2;
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter rows");
        int r = s.nextInt();
        System.out.println("enter columns");
        int c = s.nextInt();
        int[][] matrix = new int[r][c];
        System.out.println("enter " + r * c + " elements");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = s.nextInt();
            }
        }
        System.out.println();
        printMatrix(matrixRotate(matrix));
    }
}
