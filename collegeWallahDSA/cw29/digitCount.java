package cw29;

//digit count using recursion
public class digitCount {

    public static int dc(int n) {
        if (n <= 10) {
            return n;
        }
        return n % 10 + dc(n / 10);
    }

    public static void main(String[] args) {
        System.out.println(dc(123));
    }
}
