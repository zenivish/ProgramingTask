package week14;
import java.util.Scanner;
public class Ex3Cafe20 {
    
    public static void menu(String customorName, boolean isMember, int visitHour) {
        System.out.println("Welcome " + customorName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy off 10% off every purchase!");
        }
        if ( visitHour >= 14 && visitHour <= 16 ) {
            System.out.println("Happy Hour! 20% discount on all drinks");            
        }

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
        int[] itemPrices = {15000, 2000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int discountPercent = 0;

        if (promoCode.equals("DISCOUNT50")) {
            discountPercent += 50;
        } else if (promoCode.equals("DISCOUNT30")) {
            discountPercent += 30;   
        } else {
            System.out.println("Invalid");
        }

        if (isMember) {
            discountPercent += 10;
        }

        int discountAmount = (total * discountPercent) / 100;
        return discountAmount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        System.out.print("Are you a member (y/n)? ");
        String memberInput = sc.nextLine().trim().toLowerCase();
        boolean isMember = memberInput.equals("y");

        System.out.print("Enter visit hour (0-23): ");
        int visitHour = sc.nextInt();

        System.out.println();
        menu(customerName, isMember, visitHour);

        System.out.print("\nEnter the menu number you want to order: ");
        int menuChoice = sc.nextInt();

        System.out.print("Enter the number of items you want to order: ");
        int itemCount = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter promo code: ");
        String promoCode = sc.nextLine();

        int totalPayment = calculateTotalPrice20 (menuChoice, itemCount);
        int discount = calculateDiscount (totalPayment, promoCode, isMember);
        int finalTotal = totalPayment - discount;

        System.out.println("\nTotal price: Rp" + totalPayment);
        System.out.println("Discount amount: Rp" + discount);
        System.out.println("Total to be paid: Rp" + finalTotal);

        sc.close();
    }
}
