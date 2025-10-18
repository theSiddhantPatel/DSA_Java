package cw21;

import java.util.Scanner;

public class transposeMatrix {
    static void printTransposeMatrix(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int[][] matrixTranspose(int[][] matrix) {
        int[][] transpose = new int[matrix[0].length][matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                transpose[j][i] = matrix[i][j];
            }

        }
        return transpose;
    }

    // inplace transpose only works for (square matrix )
    static int[][] matrixTranspose2(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i; j < matrix[0].length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }

        }
        return matrix;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter number of rows of matrix");
        int r = s.nextInt();
        System.out.println("Enter number of columns of columns");
        int c = s.nextInt();
        System.out.println("Enter " + r * c + " elements");
        int matrix[][] = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = s.nextInt();
            }
        }
        System.out.println();
        // printTransposeMatrix(matrixTranspose(matrix));
        printTransposeMatrix(matrixTranspose2(matrix));

    }
}