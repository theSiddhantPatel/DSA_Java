package contest.weekly473.java;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class q1 {

    public long removeZeros(long n) {
        long num = 0;
        long mul = 1;
        while (n > 0) {
            long rem = n % 10;
            if (rem > 0) {
                num = num + mul * rem;
                mul *= 10;
            }
            n = n / 10;
        }
        return num;
    }

    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                nums[i] = nums[i] * (-1);
            }
        }
        Arrays.sort(nums);
        long sum = 0;
        for (int i = 0; i < n / 2; i++) {
            sum -= nums[i] * nums[i];
        }
        for (int i = (n / 2) + 1; i < n; i++) {
            sum += nums[i] * nums[i];
        }
        return sum;
    }

    public int countStableSubarrays(int[] capacity) {
        int n = capacity.length;
        int count = 0;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + capacity[i];
        }
        for (int l = 0; l < n; l++) {
            Map<Long, Integer> freq = new HashMap<>();

            for (int r = l + 2; r < n; r++) {
                if (capacity[r] == capacity[l]) {
                    freq.put(prefix[r], freq.getOrDefault(prefix[r], 0) + 1);
                }
            }
            long target = (long) capacity[l] + prefix[l + 1];
            count += freq.getOrDefault(target, 0);
        }
        return count;
    }

    public int countStableSubarrays2(int[] capacity) {
        int n = capacity.length;
        int count = 0;

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + capacity[i];
        }

        Map<Long, Integer> freqMap = new HashMap<>();

        for (int i = 2; i < n; i++) {
            if (i - 2 >= 0) {
                long key = (long) capacity[i - 2] + prefix[i - 1];
                freqMap.put(key, freqMap.getOrDefault(key, 0) + 1);
            }
            long target = prefix[i];
            count += freqMap.getOrDefault(target, 0);
        }

        return count;
    }

    public long countStableSubarrays3(int[] capacity) {
        int n = capacity.length;
        if (n < 3) {
            return 0L;
        }
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + capacity[i];
        }
        Map<Integer, Map<Long, Integer>> seen = new HashMap<>();
        long count = 0L;
        for (int r = 2; r < n; r++) {
            int lToAdd = r - 2;
            long prefixForLplus1 = prefix[lToAdd + 1]; // prefix[l+1]
            seen.computeIfAbsent(capacity[lToAdd], k -> new HashMap<>())
                    .merge(prefixForLplus1, 1, Integer::sum);
            long needed = prefix[r] - capacity[r]; // prefix[l+1] must equal this
            Map<Long, Integer> inner = seen.get(capacity[r]);
            if (inner != null) {
                count += inner.getOrDefault(needed, 0);
            }
        }

        return count;
    }
}
