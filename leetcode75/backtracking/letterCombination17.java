
import java.util.ArrayList;
import java.util.List;

public class letterCombination17 {

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.length() == 0) {
            return res;
        }
        String[] mapping = new String[]{
            "", // 0
            "", // 1
            "abc", // 2
            "def", // 3
            "ghi", // 4
            "jkl", // 5
            "mno", // 6
            "pqrs", // 7
            "tuv", // 8
            "wxyz" // 9
        };
        backtrack(res, digits, "", 0, mapping);
        return res;
    }

    private void backtrack(List<String> res, String digits, String current, int index, String[] mapping) {
        if (index == digits.length()) {
            res.add(current);
            return;
        }
        String letters = mapping[digits.charAt(index) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            backtrack(res, digits, current + letters.charAt(i), index + 1, mapping);
        }
    }

    public static void main(String[] args) {
        letterCombination17 x = new letterCombination17();
        System.out.println(x.letterCombinations("23"));
    }

    public List<String> letterCombinations2(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return res;
        }

        String[] mapping = {
            "", // 0
            "", // 1
            "abc", // 2
            "def", // 3
            "ghi", // 4
            "jkl", // 5
            "mno", // 6
            "pqrs",// 7
            "tuv", // 8
            "wxyz" // 9
        };

        // start with an empty string to build upon
        res.add("");

        for (int pos = 0; pos < digits.length(); pos++) {
            int d = digits.charAt(pos) - '0';
            String letters = mapping[d];

            // If digit is 0 or 1 (no letters), skip or clear result
            if (letters.length() == 0) {
                // skip adding combinations for 0/1; here we just continue
                continue;
            }

            List<String> next = new ArrayList<>();
            for (String prefix : res) {
                for (int j = 0; j < letters.length(); j++) {
                    next.add(prefix + letters.charAt(j));
                }
            }
            res = next; // move to next stage
        }

        return res;
    }

}
