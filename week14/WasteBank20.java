package week14;
import java.util.Scanner;
public class WasteBank20 {

    static Scanner sc = new Scanner(System.in);
    static final double PRICE_PER_KG = 3000;

    static double[] inputDeposits(int n) {
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the deposit weight of customer " + (i + 1) + " (kg): ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }

    static void displayDeposits(double[] deposits) {
        System.out.println("Deposit Data:");
        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }

    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double weight : deposits) {
            total += weight;
        }
        return total;
    }

    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }

    static int topDepositor(double[] deposits) {
        int topIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[topIndex]) {
                topIndex = i;
            }
        }
        return topIndex;
    }

    public static void main(String[] args) {
        System.out.print("Enter the number of customers: ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(n);

        System.out.println();
        displayDeposits(deposits);

        System.out.println("\nBalance of each customer (Rp3,000 per kg):");
        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], PRICE_PER_KG);
            System.out.println("Customer " + (i + 1) + ": Rp" + balance);
        }

        System.out.println("\nTotal deposit weight: " + totalDeposits(deposits) + " kg");

        int top = topDepositor(deposits);
        System.out.println("Top depositor: Customer " + (top + 1) + " with " + deposits[top] + " kg");

        sc.close();
    }
}
