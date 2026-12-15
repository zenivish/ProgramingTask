package week02;

import java.util.Scanner;

public class Casestudy2_20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // input for land dimensions
        System.out.print("Enter land width (meters): ");
        double landWidth = scanner.nextDouble();

        System.out.print("Enter land length (meters): ");
        double landLength = scanner.nextDouble();

        System.out.print("Enter circular pond diameter (meters): ");
        double diameter = scanner.nextDouble();

        System.out.print("Enter square pond side length (meters): ");
        double sideLength = scanner.nextDouble();

        // Calculate
        double landArea = landWidth * landLength;
        double radius = diameter / 2;
        double circlePondArea = Math.PI * radius * radius;
        double squarePondArea = sideLength * sideLength;
        double grassArea = landArea - circlePondArea - squarePondArea;

        // Display results
        System.out.println("land area = " + landArea);
        System.out.println("circle pond area = " + circlePondArea);
        System.out.println("square pond area = " + squarePondArea);
        System.out.println("grass area = " + grassArea);
 
        scanner.close();
    }
}