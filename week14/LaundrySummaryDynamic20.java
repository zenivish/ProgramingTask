package week14;
import java.util.Scanner;
public class LaundrySummaryDynamic20 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] services, String[] days) {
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
            System.out.printf("%8s", day);
        }
        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-14s%-10d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%8d", data[i][j]);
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
        System.out.print("Enter the number of services: ");
        int serviceCount = sc.nextInt();
        System.out.print("Enter the number of days: ");
        int dayCount = sc.nextInt();
        sc.nextLine();

        String[] services = new String[serviceCount];
        int[] prices = new int[serviceCount];
        String[] days = new String[dayCount];

        for (int i = 0; i < serviceCount; i++) {
            System.out.print("Enter the name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine();
            System.out.print("Enter the price per kg of " + services[i] + ": ");
            prices[i] = sc.nextInt();
            sc.nextLine();
        }

        for (int j = 0; j < dayCount; j++) {
            days[j] = "Day " + (j + 1);
        }

        int[][] data = new int[serviceCount][dayCount];
        inputData(data, services, days);

        System.out.println("\n===== LAUNDRY SUMMARY =====");
        displayTable(data, services, prices, days);

        System.out.println();
        for (int i = 0; i < serviceCount; i++) {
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
