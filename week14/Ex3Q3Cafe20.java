package week14;
import java.util.Scanner;
public class Ex3Q3Cafe20 {

    public static void menu() {
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPrice20(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grandTotal = 0;
        int menuChoice;

        menu();

        do {
            System.out.print("\nEnter the menu number you want to order (0 to finish): ");
            menuChoice = sc.nextInt();

            if (menuChoice == 0) {
                break;
            }

            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
            } else {
                System.out.print("Enter the number of items you want to order: ");
                int itemCount = sc.nextInt();

                int totalPayment = calculateTotalPrice20(menuChoice, itemCount);
                System.out.println("Subtotal: Rp" + totalPayment);
                grandTotal += totalPayment;
            }
        } while (true);

        System.out.println("\nGrand total of the order: Rp" + grandTotal);

        sc.close();
    }
}
