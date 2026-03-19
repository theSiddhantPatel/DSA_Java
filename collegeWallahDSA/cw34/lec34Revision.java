package cw34;

public class lec34Revision {

    public static String removeTargetChar(String str, int i, char target) {
        if (i == str.length()) {
            return "";
        }

        // if (str.charAt(i) == target) {
        //     return removeTargetChar(str, i + 1, target);
        // } else {
        //     return str.charAt(i) + removeTargetChar(str, i + 1, target);
        // }
        //let's make it simple
        if (str.charAt(i) != target) {
            return str.charAt(i) + removeTargetChar(str, i + 1, target);

        }
        return removeTargetChar(str, i + 1, target);
    }

    public static String strRev(String str, int i, int j) {
        if (i >= j) {
            return str;
        }
        char[] ch = str.toCharArray();
        char temp = ch[i];
        ch[i] = ch[j];
        ch[j] = temp;
        return strRev(new String(ch), i + 1, j - 1);
    }

    // public static String removeTargetChar2(String str, char target) {
    //     if (str.substring(1).length() == 0) {
    //         return "";
    //     }
    //     if (str.charAt(0) != target) {
    //         return str.charAt(0) + removeTargetChar(str, i + 1, target);
    //     }
    //     return removeTargetChar(str, target);
    // }
    public static String reverseStr(String str) {
        if (str.length() == 0) {
            return "";
        }
        return reverseStr(str.substring(1)) + str.charAt(0);
    }

    public static boolean checkPalindrome(String str, int i, int j) {
        if (i >= j) {
            return true;
        }
        if (str.charAt(i) == str.charAt(j)) {
            return checkPalindrome(str, i + 1, j - 1);
        }
        return false;
    }

    public static void main(String[] args) {
        String str = "abccba";
        // System.out.println(removeTargetChar(str, 0, 'a'));

        // System.out.println(strRev(str, 0, 5));
        // System.out.println(reverseStr(str));
        System.out.println(checkPalindrome(str, 0, 5));

    }

}
