package cw33;

import java.util.ArrayList;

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

    public static void allIndicesOfTarget(int arr[], int target, int i) {
        if (i == arr.length) {
            return;
        }
        if (arr[i] == target) {
            System.out.print(i + " ");
        }
        allIndicesOfTarget(arr, target, i + 1);
    }

    //using arraylist 
    public static ArrayList<Integer> allIndicesOfTargetinArr(int arr[], int target, int i) {
        if (i == arr.length) {
            return new ArrayList<>();
        }

        ArrayList<Integer> result = allIndicesOfTargetinArr(arr, target, i + 1);

        if (arr[i] == target) {
            result.add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 6, 7, 8, 90, 5};
        // System.out.println(searchInArray(arr, 51, 0));
        // allIndicesOfTarget(arr, 5, 0);
        System.out.println(allIndicesOfTargetinArr(arr, 5, 0));
    }
}
