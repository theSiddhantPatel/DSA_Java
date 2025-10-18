package cw33;

public class lec33Revision {

    public static int searchInArray(int arr[], int target, int i) {
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == target) {
            return i;
        }
        return searchInArray(arr, target, i + 1);
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 6, 7, 8, 90, 5};
        System.out.println(searchInArray(arr, 5, 0));

    }
}
