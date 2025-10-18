package cw32;

//print an array using recursion
public class arrPrint {

    public static void printArray(int arr[], int idx) {
        if (idx >= arr.length) {
            return;
        }
        System.out.print(arr[idx] + " ");
        printArray(arr, idx + 1);
    }

    public static void printRevArray(int arr[], int idx) {
        if (idx < 0) {
            return;
        }
        System.out.print(arr[idx] + " ");
        printRevArray(arr, idx - 1);
    }

    public static int arrMax(int arr[], int i) {
        if (i == arr.length) {
            return Integer.MIN_VALUE;
        }

        return Math.max(arr[i], arrMax(arr, i + 1));
    }

    public static int arrSum(int arr[], int i) {
        if (i == arr.length) {
            return 0;
        }
        return arr[i] + arrSum(arr, i + 1);
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int index = 0;
        // printArray(arr, index);
        // printRevArray(arr, index);
        // System.out.println(arrMax(arr, 0));
        System.out.println(arrSum(arr, index));
    }
}
