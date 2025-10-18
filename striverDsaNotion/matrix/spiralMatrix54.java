package striverDsaSheet.matrix;

import java.util.ArrayList;
import java.util.List;

public class spiralMatrix54 {

    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> list = new ArrayList();
        int m = matrix.length;
        int n = matrix[0].length;
        int total = m * n;
        int elements = 0;
        int topRow = 0, bottomRow = m - 1;
        int leftCol = 0, rightCol = n - 1;

        while (elements < total) {
            for (int i = leftCol; i <= rightCol && elements++ < total; i++) {
                list.add(matrix[topRow][i]);

            }
            topRow++;

            for (int i = topRow; i <= bottomRow && elements++ < total; i++) {
                list.add(matrix[i][rightCol]);

            }
            rightCol--;

            for (int i = rightCol; i >= leftCol && elements++ < total; i--) {
                list.add(matrix[bottomRow][i]);

            }
            bottomRow--;

            for (int i = bottomRow; i >= topRow && elements++ < total; i--) {
                list.add(matrix[i][leftCol]);
            }
            leftCol++;
        }
        return list;
    }
}
