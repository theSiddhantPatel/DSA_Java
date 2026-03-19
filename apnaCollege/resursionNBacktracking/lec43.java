
import java.util.ArrayList;

public class lec43 {

    public static void allSubsets(int[] arr, ArrayList<Integer> ans, int index) {
        if (index == arr.length) {
            System.out.print(ans + " ");
            return;
        }
        //include
        ans.add(arr[index]);
        allSubsets(arr, ans, index + 1);
        //backtrack
        ans.remove(ans.size() - 1);
        //exclude
        allSubsets(arr, ans, index + 1);

    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        ArrayList<Integer> list = new ArrayList<>();
        allSubsets(arr, list, 0);
    }

}
