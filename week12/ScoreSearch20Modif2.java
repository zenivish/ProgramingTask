package week12;
import java.util.Scanner;
public class ScoreSearch20Modif2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] scores = new int[n];

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter score #" + (i + 1) + ": ");
            scores[i] = sc.nextInt();
        }

        System.out.print("Enter key number: ");
        int key = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index: " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The value you are looking for was not found: score " + key + " does not exist in the array of " + scores.length + " elements.");
        }
        sc.close();
    }
}
