package week03;

import java.util.Scanner;
public class PakAliWisnu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Data Type
        int price;
        int downPayment;
        int month;
        int monthlyPayment;
        double interestRate = 0.02;
        
        //Input
        System.out.println("Input price of motorcycle: ");
        price = input.nextInt();
        System.out.println("Input down payment: ");
        downPayment = input.nextInt();
        System.out.println("Input month of installment: ");
        month = input.nextInt();
        

        //Calculate
        monthlyPayment = (int) ((price - downPayment) / month + (price - downPayment) * interestRate);

        //Output
        System.out.println("Monthly payment = " + monthlyPayment);

        input.close();
    }
}
