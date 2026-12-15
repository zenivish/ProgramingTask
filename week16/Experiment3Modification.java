package week16;
import java.util.Scanner;

public class Experiment3Modification {
    static double calculateProfit(double balance, int years, double profitPercent) {
        if (years == 0) {
            return (balance);
        } else {
            return ((1 + profitPercent / 100) * calculateProfit(balance, years - 1, profitPercent));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Initial balance amount: ");
        double initialBalance = sc.nextDouble();
        System.out.print("Profit percentage (%): ");
        double profitPercent = sc.nextDouble();
        System.out.print("Investment duration (years): ");
        int years = sc.nextInt();

        System.out.println("Balance after " + years + " years with " + profitPercent + "% profit: ");
        System.out.println(calculateProfit(initialBalance, years, profitPercent));
    }
}
