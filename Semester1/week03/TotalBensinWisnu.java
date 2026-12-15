package week03;

import java.util.Scanner;
public class TotalBensinWisnu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Data Type
        int distance;
        int fuelPrice = 10000;
        double fuelConsumption;

        //Input
        System.out.println("Input distance of trip (in km): ");
        distance = input.nextInt(); 

        //Calculate
        fuelConsumption = distance / 2;
        fuelPrice = (int) (fuelConsumption * fuelPrice);

        //Output
        System.out.println("Fuel consumption = " + fuelConsumption + " liters");
        System.out.println("Total fuel price = " + fuelPrice);

        input.close();
    } 
}