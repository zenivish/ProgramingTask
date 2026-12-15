package week14;
public class CafeVisitors20 {

    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    static void listVisitorsByTable(int tableNumber, String... visitorNames) {
        System.out.println("Table " + tableNumber + " - Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    static int calculateTotalPurchase(int... prices) {
        int total = 0;
        for (int price : prices) {
            total += price;
        }
        return total;
    }

    public static void main(String[] args) {
        listVisitors("Ali", "Budi", "Citra");
        listVisitors("Andi");
        listVisitors("Doni", "Eti", "Fahmi", "Galih");
        listVisitors();

        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(guests);

        listVisitorsByTable(4, "Budi", "Citra");

        System.out.println("Total (1 item): Rp" + calculateTotalPurchase(15000));
        System.out.println("Total (3 items): Rp" + calculateTotalPurchase(15000, 20000, 12000));
        System.out.println("Total (5 items): Rp" + calculateTotalPurchase(15000, 20000, 22000, 10000, 18000));
    }
}