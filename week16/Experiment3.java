package week16;
import java.util.Scanner;
public class Experiment3 {
    static double calculateProfit(double balance, int years) {
        if (years == 0 ) {
            return (balance);
        } else {
            return (1.11 * calculateProfit(balance, years - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Initial balance amount: ");
        double initialBalance = sc.nextDouble();
        System.out.print("Investment duration (years): ");
        int years = sc.nextInt();

        System.out.println("Balance after " + years + " years: ");
        System.out.println(calculateProfit(initialBalance, years));
    }
    
}
