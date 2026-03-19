package contest.weekly470.java;
//https://leetcode.com/problems/longest-subsequence-with-non-zero-bitwise-xor/

public class q3702 {

    public int longestSubsequence(int[] nums) {
        int totalXor = 0;
        boolean hasNonZero = false;

        for (int num : nums) {
            totalXor ^= num;
            if (num != 0) {
                hasNonZero = true;
            }
        }

        if (totalXor != 0) {
            return nums.length;
        }
        //if n number's xor is zero then exclude 1 element(not zero, means >0, zero not matters in xor). it is guranteed that xor is not 0

        if (hasNonZero) {// if any element is non zero then and total xor =0 , means you should discard one element from array
            return nums.length - 1;
        }

        return 0;// if array contains only zeros then return 0
    }

    public static void main(String[] args) {
        q3702 x = new q3702();
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int a = x.longestSubsequence(nums);
        System.out.println(a);
    }

}
