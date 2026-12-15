package week16;
import java.util.Scanner;

// Attendance number 20 (even): sum of the first N even numbers (2 + 4 + 6 + 8 + ...)
public class Assignment1 {
    static int sumEvenRecursive(int n) {
        if (n == 0) {
            return (0);
        } else {
            int sum = sumEvenRecursive(n - 1);
            System.out.print((n > 1 ? " + " : "") + 2 * n);
            return (sum + 2 * n);
        }
    }

    static int sumEvenIterative(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print((i > 1 ? " + " : "") + 2 * i);
            sum = sum + 2 * i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("Recursive:");
        System.out.println(" = " + sumEvenRecursive(n));

        System.out.println();
        System.out.println("Iterative:");
        System.out.println(" = " + sumEvenIterative(n));
    }
}
