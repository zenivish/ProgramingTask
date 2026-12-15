package week02;

import java.util.Scanner;
public class Bank20 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int initSaveAmount, savPeriod;
       double finalSavAmount, interest, interestPercent = 0.2;
       System.out.print("Input your initial saving amount: ");
       initSaveAmount = sc.nextInt();
       System.out.print("Input your saving period (in years): ");
       savPeriod = sc.nextInt();
       interest = savPeriod * interestPercent * initSaveAmount;
       finalSavAmount = initSaveAmount + interest;
       System.out.println("interest" + interest);
       System.out.println("Final saving amount" + finalSavAmount);
       sc.close();
    }
}     