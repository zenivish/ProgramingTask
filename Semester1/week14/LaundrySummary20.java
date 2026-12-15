package week14;
import java.util.Scanner;
public class LaundrySummary20 {

    static void inputData(int[][] data, String[] services, String[] days) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print("Enter the weight (kg) of " + services[i] + " on " + days[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.printf("%-14s%-10s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%6s", day);
        }
        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-14s%-10d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%6d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayTopService(int[][] data, String[] services) {
        int topIndex = 0;
        for (int i = 1; i < services.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, topIndex)) {
                topIndex = i;
            }
        }
        System.out.println("Service with the highest total laundry weight: "
                + services[topIndex] + " (" + totalPerService(data, topIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int busiestIndex = 0;
        int maxTotal = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (dayTotal > maxTotal) {
                maxTotal = dayTotal;
                busiestIndex = j;
            }
        }
        return busiestIndex;
    }

    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            System.out.println(services[i] + ": Rp" + income);
            totalIncome += income;
        }
        System.out.println("Total income: Rp" + totalIncome);
    }

    public static void main(String[] args) {
        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int[][] data = new int[services.length][days.length];

        inputData(data, services, days);

        System.out.println("\n===== LAUNDRY SUMMARY =====");
        displayTable(data, services, prices, days);

        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.println("Total " + services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(data, services);

        int busiest = busiestDay(data);
        System.out.println("Busiest day: " + days[busiest]);

        System.out.println("\nIncome per service:");
        displayIncome(data, services, prices);
    }
}
