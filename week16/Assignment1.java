package week16;
import java.util.Scanner;

// Attendance number 20 (even) -> sum of the first N even numbers (2 + 4 + 6 + 8 + ...)
public class Assignment1 {
    // Recursive: prints each term while the calls return (substitution phase) and returns the total
    static int sumEvenRecursive(int n) {
        if (n == 0) {
            return (0);
        } else {
            int sum = sumEvenRecursive(n - 1);
            int term = 2 * n;
            if (n > 1) {
                System.out.print(" + ");
            }
            System.out.print(term);
            return (sum + term);
        }
    }

    static int sumEvenIterative(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            int term = 2 * i;
            if (i > 1) {
                System.out.print(" + ");
            }
            System.out.print(term);
            sum = sum + term;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("Recursive:");
        int recursiveTotal = sumEvenRecursive(n);
        System.out.println(" = " + recursiveTotal);

        System.out.println();
        System.out.println("Iterative:");
        int iterativeTotal = sumEvenIterative(n);
        System.out.println(" = " + iterativeTotal);
    }
}
