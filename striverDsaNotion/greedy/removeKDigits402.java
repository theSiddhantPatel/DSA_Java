package striverDsaNotion.greedy;

public class removeKDigits402 {

    public String removeKdigits(String num, int k) {
        if (k == num.length()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();

        for (char digit : num.toCharArray()) {
            while (k > 0 && sb.length() > 0 && sb.charAt(sb.length() - 1) > digit) {
                sb.deleteCharAt(sb.length() - 1);
                //sb.charAt(sb.length() - 1) = The most recently added (last) digit in our result
                k--;
            }
            sb.append(digit);
        }
        //if num's chars are not in increasing order , remove the most significant largest bit

        while (k > 0) {
            sb.deleteCharAt(sb.length() - 1);
            k--;
        }

        int start = 0;
        while (start < sb.length() && sb.charAt(start) == '0') {
            start++;
        }
        String res = sb.substring(start);
        return res.isEmpty() ? "0" : res;
    }

    public static void main(String[] args) {
        removeKDigits402 x = new removeKDigits402();
        System.out.println(x.removeKdigits("1432219", 3));
    }
}
