// package apnaCollege.resursionNBacktracking.lec45;

public class lec42 {

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static boolean isSorted(int[] arr, int i) {
        if (i + 1 >= arr.length) {
            return true;
        }
        if (arr[i] > arr[i + 1]) {
            return false;
        }
        return isSorted(arr, i + 1);

    }

    public static boolean recursiveBinarySearch(int[] arr, int target, int i, int j) {
        if (i > j) {
            return false;
        }

        int mid = (i + j) / 2;
        //int mid = (i + j) / 2 and int mid =i+ (j-i) / 2;  both are same , what is the differrence?
        //The Difference: Integer Overflow

        if (arr[mid] == target) {
            return true;
        }
        if (arr[mid] > target) {
            return recursiveBinarySearch(arr, target, i, mid - 1);
        } else {
            return recursiveBinarySearch(arr, target, mid + 1, j);
        }

    }

    public static void main(String[] args) {
        // System.out.println(fibonacci(5));
        // int[] arr = {10, 1};
        // System.out.println(isSorted(arr, 0));
        int[] arr = {8, 1, 2, 3, 4, 5, 6};
        System.out.println(recursiveBinarySearch(arr, 1, 0, 6));
    }

}
