package week16;
import java.util.Scanner;

public class Experiment1Q2 {
    static int factorialRecursive(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * factorialRecursive(n - 1));
        }
    }

    static int factorialIterative(int n) {
        int factor = 1;
        for (int i = n; i >= 1; i--) {
            factor = factor * i;
        }
        return factor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("factorialRecursive(" + n + ") = " + factorialRecursive(n));
        System.out.println("factorialIterative(" + n + ") = " + factorialIterative(n));
    }
}
