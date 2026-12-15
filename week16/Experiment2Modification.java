package week16;
import java.util.Scanner;

public class Experiment2Modification {
    static int calculatePower(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * calculatePower(x, y - 1));
        }
    }

    // Builds the power series, e.g. x = 2, y = 5 -> "2x2x2x2x2x1"
    static String powerSeries(int x, int y) {
        if (y == 0) {
            return "1";
        } else {
            return x + "x" + powerSeries(x, y - 1);
        }
    }

    static int calculatePowerIterative(int x, int y) {
        int result = 1;
        for (int i = 1; i <= y; i++) {
            result = result * x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number to calculate: ");
        int number = sc.nextInt();
        System.out.print("Exponent: ");
        int exponent = sc.nextInt();

        int recursiveResult = calculatePower(number, exponent);
        int iterativeResult = calculatePowerIterative(number, exponent);

        System.out.println("Recursive : " + powerSeries(number, exponent) + " = " + recursiveResult);
        System.out.println("Iterative : " + iterativeResult);
        System.out.println("Same result? " + (recursiveResult == iterativeResult));
    }
}
