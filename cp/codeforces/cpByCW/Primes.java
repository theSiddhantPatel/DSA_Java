import java.util.Scanner;

public class Primes {
    public static boolean isPrime(int n) {
        n = n - 2;
        if (n % 2 == 0 || n == 1)
            return false;
        for (int i = 3; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        if (isPrime(n)) {
            System.out.print(2 + " ");
            System.out.println(n - 2);

        } else
            System.out.println(-1);

    }
}