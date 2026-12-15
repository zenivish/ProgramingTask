package week03;

import java.util.Scanner;
public class CalculateTotalPaymentWisnu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Data Type
        double price;
        double discount;
        double discountCode = 0.15;
        double totalPayment;

        //Input
        System.out.println("Input price of item: ");
        price = input.nextDouble();
        
        //Calculate discount
        discount = price * discountCode;
        totalPayment = price - discount;

        //Output
        System.out.println("Discount = " + discount);
        System.out.println("Total payment = " + totalPayment);

        input.close();
    }
}

