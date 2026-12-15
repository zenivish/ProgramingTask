package week15;
import java.util.Scanner;
public class Employee20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int employeeCount = sc.nextInt();

        String[] names = new String[employeeCount];

        double[][] workingHours = new double[employeeCount][5];

        for (int i = 0; i < employeeCount; i++) {

            System.out.print("Enter employee name: ");
            names[i] = sc.next();

            for (int j = 0; j < 5; j++) {

                double hours;

                do {
                    System.out.print("Day " + (j + 1) + ": ");
                    hours = sc.nextDouble();

                    if (hours < 0 || hours > 12) {
                        System.out.println("Invalid hours, please try again!");
                    }

                } while (hours < 0 || hours > 12);

                workingHours[i][j] = hours;
            }
        }

        for (int i = 0; i < employeeCount; i++) {

            double total = 0;

            for (int j = 0; j < 5; j++) {
                total += workingHours[i][j];
            }

            double maxHours = findMaxHours(workingHours[i]);

            String status = determineOvertimeStatus(total);

            System.out.println("\nEmployee: " + names[i]);
            System.out.println("Total Hours: " + total);
            System.out.println("Maximum Hours: " + maxHours);
            System.out.println("Status: " + status);
        }

        double highestDayTotal = 0;
        int highestDay = 0;

        for (int j = 0; j < 5; j++) {

            double dayTotal = 0;

            for (int i = 0; i < employeeCount; i++) {
                dayTotal += workingHours[i][j];
            }

            System.out.println("Day " + (j + 1) + " Total: " + dayTotal);

            if (dayTotal > highestDayTotal) {
                highestDayTotal = dayTotal;
                highestDay = j + 1;
            }
        }

        System.out.println("Highest Working Day: Day " + highestDay);
        System.out.println("Highest Total Hours: " + highestDayTotal);
    }

    public static double findMaxHours(double[] hours) {
        double max = hours[0];

        for(int i = 0; i < hours.length; i++) {
            if (hours[i] > max) {
                max =  hours[i];
            }
        }
        return max;
    }

    public static String determineOvertimeStatus(double total) {

        if (total > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }

    
}
