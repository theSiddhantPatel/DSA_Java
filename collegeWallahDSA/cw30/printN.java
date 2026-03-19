package cw30;

public class printN {

    static int sum = 0;

    public static int printUptoN(int n) {
        int total = 0;
        if (n == 0) {

            return 0;
        }
        printUptoN(n - 1);
        if (n % 2 == 0) {
            total -= n;
        }
        total += n;
        return total;
    }

    public static int sumUptoN(int n) {
        if (n == 0) {
            return sum;
        }
        sum += n + sumUptoN(n - 1);
        return sum;

    }

    public static int altSum(int n) {
        if (n == 1) {
            return 1;
        }
        return (n % 2 == 0) ? (-n + altSum(n - 1)) : (n + altSum(n - 1));
    }

    public static void main(String[] args) {
        // System.out.println(printUptoN(15));
        // System.out.println(sumUptoN(10));
        System.out.println(altSum(5));
        System.out.println(altSum(3));
    }
}
