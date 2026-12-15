package week12;
import java.util.Scanner;
public class Assignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {
            "Fried Rice", "Fried Noodles", "Toast", "French Fries", 
            "Pulled Tea", "Cappuccino", "Chocolate Ice"
        };
        int[] prices = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("-- CAMPUS CAFE MENU --");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp " + prices[i]);
        }

        System.out.print("\nSearch menu item name: ");
        String searchKey = sc.nextLine();
        boolean isFound = false;

        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(searchKey)) {
                System.out.println("Menu found! " + menu[i] + " price is Rp " + prices[i]);
                isFound = true;
                break;
            }
        }
        if (!isFound) {
            System.out.println("Sorry, " + searchKey + " is not available on the menu.");
        }

        System.out.print("\nEnter the number of items to order: ");
        int itemCount = sc.nextInt();
        sc.nextLine();

        String[] orderedItems = new String[itemCount];
        int[] orderedPrices = new int[itemCount];
        int totalCost = 0;

        for (int i = 0; i < itemCount; i++) {
            while (true) {
                System.out.print("Select menu name for item #" + (i + 1) + ": ");
                String selectedMenu = sc.nextLine();
                int foundIndex = -1;

                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(selectedMenu)) {
                        foundIndex = j;
                        break;
                    }
                }

                if (foundIndex != -1) {
                    orderedItems[i] = menu[foundIndex];
                    orderedPrices[i] = prices[foundIndex];
                    totalCost += prices[foundIndex];
                    break;
                } else {
                    System.out.println("Invalid menu item! Please choose from the available menu list.");
                }
            }
        }

        System.out.println("\n=== ORDER SUMMARY ===");
        for (int i = 0; i < orderedItems.length; i++) {
            System.out.println( (i + 1) +". " + orderedItems[i] + " : Rp " + orderedPrices[i]);
        }
        System.out.println("---------------------");
        System.out.println("Total Cost        : Rp " + totalCost);

        sc.close();
    }
    
}
