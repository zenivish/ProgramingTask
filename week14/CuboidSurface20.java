package week14;
import java.util.Scanner;
public class CuboidSurface20 {

    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }

    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }

    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        int surface = 2 * (calculateArea(length, width)
                         + calculateArea(length, height)
                         + calculateArea(width, height));
        return surface;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("--- Cuboid " + i + " ---");
            System.out.print("Enter the length: ");
            int length = input.nextInt();
            System.out.print("Enter the width: ");
            int width = input.nextInt();
            System.out.print("Enter the height: ");
            int height = input.nextInt();

            System.out.println("The surface area of the cuboid is " + calculateCuboidSurfaceArea(length, width, height));
            System.out.println("The volume of the cuboid is " + calculateVolume(height, length, width));
        }

        input.close();
    }
}
