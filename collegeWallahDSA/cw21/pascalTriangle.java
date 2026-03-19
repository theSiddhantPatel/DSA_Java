// package com.cw21;

// import java.util.Scanner;

// public class pascalTriangle {
//     public static int[][] createPascalTriangle(int n) {
//         int[][] matrix = new int[n][];
//         matrix[0][0] = 1;
//         for (int i = 1; i < n; i++) {
//             matrix[i] = new int[i + 1];
//             matrix[i][0] = 1;
//             for (int j = 1; j < i; j++) {
//                 matrix[i][j] += matrix[i - 1][j - 1] + matrix[i - 1][j];
//             }
//             matrix[i][i] = 1;
//         }
//         return matrix;
//     }

//     public static void printMatrix(int[][] matrix) {
//         for (int i = 0; i < matrix.length; i++) {
//             for (int j = 0; j < matrix[0].length; j++) {
//                 System.out.print(matrix[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {
//         Scanner s = new Scanner(System.in);
//         System.out.println("enter number of rows");
//         int r = s.nextInt();
//         printMatrix(createPascalTriangle(r));

//     }
// }

import java.util.Scanner;

public class pascalTriangle {
    public static int[][] createPascalTriangle(int n) {
        int[][] matrix = new int[n][];

        for (int i = 0; i < n; i++) {
            matrix[i] = new int[i + 1]; // allocate row of correct size
            matrix[i][0] = 1;
            matrix[i][i] = 1;

            for (int j = 1; j < i; j++) {
                matrix[i][j] = matrix[i - 1][j - 1] + matrix[i - 1][j];
            }
        }

        return matrix;
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] matrix1 : matrix) {
            for (int j = 0; j < matrix1.length; j++) {
                System.out.print(matrix1[j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int r = s.nextInt();
        printMatrix(createPascalTriangle(r));
        s.close();
        
    }
}
