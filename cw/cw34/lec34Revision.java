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

    public static void main(String[] args) {
        String str = "abcdae";
        System.out.println(removeTargetChar(str, 0, 'a'));

    }

}
