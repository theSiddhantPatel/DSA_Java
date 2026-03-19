package cw20;

import java.util.Scanner;

//reverse each row of a given matrix
public class matrixRowReverse {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter rows");
        int r = s.nextInt();
        System.out.println("enter columns");
        int c = s.nextInt();
        int[][] matrix = new int[r][c];
        System.out.println("enter " + r * c + " elements");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++) {
                matrix[i][j] = s.nextInt();
            }
        // reverse rows
        for (int i = 0; i < r; i++) {
            int j = 0;
            int k = c - 1;
            while (j < k) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][k];
                matrix[i][k] = temp;
                j++;
                k--;
            }
        }
        System.out.println();
        // print matrix
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();

        }
    }
}