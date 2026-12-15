package week03;

import java.util.Scanner;
public class CalculateAreaOfRectangleWisnu {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);

        //Tipe data
        int length, width, area;

        //Input
        System.out.println(" Input length of rectangle: ");
        length = input.nextInt();
        System.out.println(" Input width of rectangle: ");
        width = input.nextInt();
        
        //Calculate area
        area = length * width;

        //Output
        System.out.println(" Area of rectangle = " + area);
        
        input.close();
    }
    
}
