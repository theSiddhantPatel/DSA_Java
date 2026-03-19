// package apnaCollege.resursionNBacktracking;

public class lec41 {

    public static void numberSeries(int n) {
        if (n == 0) {
            return;
        }
        numberSeries(n - 1);
        System.out.print(n + " ");
    }

    public static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static long sumOfNnums(int n) {
        if (n == 1) {
            return 1;

        }
        return n + sumOfNnums(n - 1);
    }

    public static void main(String[] args) {
        // numberSeries(10);
        // System.out.println(factorial(10));
        System.out.println(sumOfNnums(10));

    }
}
