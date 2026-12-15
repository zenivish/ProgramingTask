package week16;
import java.util.Locale;
import java.util.Scanner;

public class Assignment2 {
    // Each stage gives a 10% discount on the price after the previous stage
    static double finalPrice(double price, int stages) {
        if (stages == 0) {
            return (price);
        } else {
            double previousPrice = finalPrice(price, stages - 1);
            double discountedPrice = previousPrice * 0.9;
            System.out.printf(Locale.US, "Price after discount stage %d: Rp%.2f%n", stages, discountedPrice);
            return (discountedPrice);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the initial price: ");
        double initialPrice = sc.nextDouble();
        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        System.out.println();
        double result = finalPrice(initialPrice, stages);

        System.out.println();
        System.out.printf(Locale.US, "Final price: Rp%.2f%n", result);
    }
}
