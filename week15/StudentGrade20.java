package week15;
import java.util.Scanner;
public class StudentGrade20 {

    public static double calculateFinalGrade(double quiz, double midterm, double finalExam, double avgAssignment) {
        return 0.35 * quiz + 0.15 * midterm + 0.30 * finalExam + 0.20 * avgAssignment;
    }

    public static String determineStatus(double finalGrade) {
        if (finalGrade > 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalStudents = 0;
        int passedStudents = 0;
        int failedStudents = 0;

        char choice;

        do {
            System.out.print("Enter student name: ");
            String name = sc.next();

            double quiz;
            do {
                System.out.print("Quiz score: ");
                quiz = sc.nextDouble();

                if (quiz < 0 || quiz > 100) {
                    System.out.println("Invalid score, please try again!");
                }
            } while (quiz < 0 || quiz > 100);

            double midterm;
            do {
                System.out.print("Midterm score: ");
                midterm = sc.nextDouble();

                if (midterm < 0 || midterm > 100) {
                    System.out.println("Invalid score, please try again!");
                }
            } while (midterm < 0 || midterm > 100);

            double finalExam;
            do {
                System.out.print("Final Exam score: ");
                finalExam = sc.nextDouble();

                if (finalExam < 0 || finalExam > 100) {
                    System.out.println("Invalid score, please try again!");
                }
            } while (finalExam < 0 || finalExam > 100);

            double totalAssignment = 0;
            for (int i = 0; i < 5; i++) {

                double assignment;

                do {
                    System.out.print("Assignment " + (i + 1) + " score: ");
                    assignment = sc.nextDouble();

                    if (assignment < 0 || assignment > 100) {
                        System.out.println("Invalid score, please try again!");
                    }
                } while (assignment < 0 || assignment > 100);

                totalAssignment += assignment;
            }
            double avgAssignment = totalAssignment / 5;

            double finalGrade = calculateFinalGrade(quiz, midterm, finalExam, avgAssignment);
            String status = determineStatus(finalGrade);

            System.out.println("\nStudent: " + name);
            System.out.println("Average Assignment: " + avgAssignment);
            System.out.println("Final Grade: " + finalGrade);
            System.out.println("Status: " + status + "\n");

            totalStudents++;
            if (status.equals("PASS")) {
                passedStudents++;
            } else {
                failedStudents++;
            }

            System.out.print("Add another student? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("\nTotal Students: " + totalStudents);
        System.out.println("Passed: " + passedStudents);
        System.out.println("Failed: " + failedStudents);
    }
}
