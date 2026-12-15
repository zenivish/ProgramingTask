package week14;
import java.util.Scanner;
public class CubePyramid20 {

    static int squareArea(int s) {
        return s * s;
    }

    static int cubeVolume(int s) {
        return s * s * s;
    }

    static int cubeSurfaceArea(int s) {
        return 6 * squareArea(s);
    }

    static double squarePyramidVolume(int s, int h) {
        return squareArea(s) * h / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY CALCULATOR =====");
            System.out.println("1. Area of a square");
            System.out.println("2. Volume of a cube");
            System.out.println("3. Surface area of a cube");
            System.out.println("4. Volume of a square pyramid");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter the side length: ");
                int s = sc.nextInt();
                System.out.println("The area of the square is " + squareArea(s));
            } else if (choice == 2) {
                System.out.print("Enter the side length: ");
                int s = sc.nextInt();
                System.out.println("The volume of the cube is " + cubeVolume(s));
            } else if (choice == 3) {
                System.out.print("Enter the side length: ");
                int s = sc.nextInt();
                System.out.println("The surface area of the cube is " + cubeSurfaceArea(s));
            } else if (choice == 4) {
                System.out.print("Enter the base side length: ");
                int s = sc.nextInt();
                System.out.print("Enter the height: ");
                int h = sc.nextInt();
                System.out.println("The volume of the square pyramid is " + squarePyramidVolume(s, h));
            } else if (choice == 0) {
                System.out.println("Thank you, program finished.");
            } else {
                System.out.println("Invalid option, please try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
