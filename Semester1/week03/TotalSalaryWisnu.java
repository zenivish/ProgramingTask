package week03;

import java.util.Scanner;
public class TotalSalaryWisnu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Data Type
        int basicSalary;
        double bonus = 0.05;
        double totalSalary;
        int mealAllowance = 600000;
        int transportAllowance = 400000;

        //Input
        System.out.println("Input basic salary: ");
        basicSalary =  input.nextInt();

        //Calculate
        bonus = basicSalary * bonus;
        totalSalary = basicSalary + bonus + mealAllowance + transportAllowance -    (0.1 * basicSalary);

        //Output
        System.out.println("Bonus = " + bonus);
        System.out.println("Total salary = " + (int) totalSalary);

        input.close();
    }
}
