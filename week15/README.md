# JOBSHEET 15 - 1D ARRAYS, 2D ARRAYS, AND FUNCTIONS

**Student Identity:**
* **Name:** Mohammad Wisnu
* **Student ID (NIM):** 264107020193
* **Class / Attendance No.:** TI 1I / 20

---

## 1: OBJECTIVES

The objectives of this practice session are:

1. Students are able to review the concepts of one-dimensional arrays, two-dimensional arrays, and functions in Java.
2. Students are able to choose the right array structure (1D or 2D) based on the needs of a case study.
3. Students are able to separate program logic into functions that are called from `main`.

---

## 2: RESULTS & ANALYSIS

### 2.1 Assignment 1: Internet Speed Evaluation for One Customer

This program reads five speed tests (in Mbps) of one customer, where a value of `0` means the connection dropped. The five values are stored in a 1D array, the failed tests are counted, and the average speed is calculated from the successful tests only. The result is classified as `ACCEPTABLE` or `NOT ACCEPTABLE` by two separate functions, `calculateAverage` and `determineStatus`, both called from `main`.

#### 2.1.1 Java Program Code
```java
package week15;
import java.util.Scanner;
public class Internet20 {
    
    public static double calculateAverage(double[] testResult, int failedCount) {
        double total = 0;
        int sucessCount = testResult.length - failedCount;

        for (double value : testResult) {
            total += value;
        }

        if (sucessCount ==0 ) {
            return 0;
        }
        return total / sucessCount;
    }

    public static String determineStatus(double average) {
        if (average >= 20) {
            return "ACCEPTABLE";
        } else {
            return "NOT ACCEPTABLE";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] testResult = new double[5];
        int failedCount = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Test " + (i + 1) + " (Mbps): ");
            testResult[i] = sc.nextDouble();
            if (testResult[i] == 0) {
                failedCount++;
            }
        }
        
        double average = calculateAverage(testResult, failedCount);
        String status = determineStatus(average);

        System.out.println("Failed tests: " + failedCount);
        System.out.println("Average of successful tests: " + average + " Mbps");
        System.out.println("Status: " + status);
    }
}
```

#### 2.1.2 Running Result / Screenshot Output

Using the example data from the jobsheet (25, 0, 30, 20, 0):

![Output Assignment 1](images/T1.png)

Special case where every test fails (0, 0, 0, 0, 0):

![Output Assignment 1 - all tests failed](images/T1_allfail.png)

#### 2.1.3 Analysis

A 1D array is the right structure here because the five tests are one list of values of the same kind, accessed by index `0` to `4`. While the values are read in `main`, every `0` increases `failedCount`.

`calculateAverage` sums all values in the array. Failed tests are `0`, so they add nothing to `total`, and dividing by `successCount` (array length minus `failedCount`) gives the average of the successful tests only. The `if (successCount == 0)` check returns `0` before the division, so the program never divides by zero when all five tests fail. `determineStatus` returns `ACCEPTABLE` when the average is `>= 20`, otherwise `NOT ACCEPTABLE`.

| No | Input (Mbps) | Failed Tests | Average | Status |
| :---: | :--- | :---: | :---: | :--- |
| 1 | `25, 0, 30, 20, 0` | 2 | 25.0 | ACCEPTABLE |
| 2 | `0, 0, 0, 0, 0` | 5 | 0.0 | NOT ACCEPTABLE |
| 3 | `10, 0, 15, 12, 5` | 1 | 10.5 | NOT ACCEPTABLE |

Row 1 matches the example in the jobsheet: (25 + 30 + 20) / 3 = **25.0**, so the status is **ACCEPTABLE**.

---

### 2.2 Assignment 2: Work Hours Summary for Several Employees

This program summarizes the working hours of several employees over 5 days. The number of employees is entered first, then the name and the hours of day 1 to day 5 for each employee. Hours must be between 0 and 12, otherwise the program shows `Invalid hours, please try again!` and asks for the same day again. The program shows the maximum hours in a single day and the overtime status of each employee, then the total hours of each day and the busiest day.

#### 2.2.1 Java Program Code
```java
package week15;
import java.util.Scanner;
public class Employee20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int employeeCount = sc.nextInt();

        String[] names = new String[employeeCount];

        double[][] workingHours = new double[employeeCount][5];

        for (int i = 0; i < employeeCount; i++) {

            System.out.print("Enter employee name: ");
            names[i] = sc.next();

            for (int j = 0; j < 5; j++) {

                double hours;

                do {
                    System.out.print("Day " + (j + 1) + ": ");
                    hours = sc.nextDouble();

                    if (hours < 0 || hours > 12) {
                        System.out.println("Invalid hours, please try again!");
                    }

                } while (hours < 0 || hours > 12);

                workingHours[i][j] = hours;
            }
        }

        for (int i = 0; i < employeeCount; i++) {

            double total = 0;

            for (int j = 0; j < 5; j++) {
                total += workingHours[i][j];
            }

            double maxHours = findMaxHours(workingHours[i]);

            String status = determineOvertimeStatus(total);

            System.out.println("\nEmployee: " + names[i]);
            System.out.println("Total Hours: " + total);
            System.out.println("Maximum Hours: " + maxHours);
            System.out.println("Status: " + status);
        }

        double highestDayTotal = 0;
        int highestDay = 0;

        for (int j = 0; j < 5; j++) {

            double dayTotal = 0;

            for (int i = 0; i < employeeCount; i++) {
                dayTotal += workingHours[i][j];
            }

            System.out.println("Day " + (j + 1) + " Total: " + dayTotal);

            if (dayTotal > highestDayTotal) {
                highestDayTotal = dayTotal;
                highestDay = j + 1;
            }
        }

        System.out.println("Highest Working Day: Day " + highestDay);
        System.out.println("Highest Total Hours: " + highestDayTotal);
    }

    public static double findMaxHours(double[] hours) {
        double max = hours[0];

        for(int i = 0; i < hours.length; i++) {
            if (hours[i] > max) {
                max =  hours[i];
            }
        }
        return max;
    }

    public static String determineOvertimeStatus(double total) {

        if (total > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }

    
}
```

#### 2.2.2 Running Result / Screenshot Output

Using the example data from the jobsheet (Sari and Joko):

![Output Assignment 2](images/T2.png)

Entering invalid hours (`13` and `-1`) on day 2:

![Output Assignment 2 - invalid hours](images/T2_invalid.png)

#### 2.2.3 Analysis

The working hours use a 2D array `double[employeeCount][5]`, where the row is the employee and the column is the day. Names cannot share the `double` array, so they are kept in a parallel `String[] names` with the same row index. The validation uses `do-while`: the question for a day is asked at least once and repeated while `hours < 0 || hours > 12`.

For each employee, `main` adds up the row to get `total`, passes the row `workingHours[i]` to `findMaxHours`, and passes `total` to `determineOvertimeStatus` (`OVERTIME` if `total > 40`). Daily totals are calculated with the loops swapped: the outer loop goes over columns (days) and the inner loop over rows (employees). The day with the largest total is kept in `highestDay`.

| Employee | Day 1-5 | Total | Max | Status |
| :--- | :--- | :---: | :---: | :--- |
| Sari | `8, 9, 10, 8, 9` | 44.0 | 10.0 | OVERTIME |
| Joko | `7, 8, 8, 6, 8` | 37.0 | 8.0 | NO OVERTIME |
| Budi (invalid test) | `8, 9, 8, 8, 8` | 41.0 | 9.0 | OVERTIME |

For Sari and Joko, the daily totals are 15, 17, 18, 14, 17, so the highest day is **Day 3** with **18.0** hours, as in the jobsheet. In the Budi test, `13` and `-1` on day 2 each print the error message and the program asks for day 2 again until `9` is accepted.

---

### 2.3 Assignment 3: Student Grade Summary Using Functions

This program summarizes the final grades of one class. For each student it reads the name, the Quiz, Midterm, and Final Exam scores, and 5 Assignment scores (all 0-100, asked again if invalid). The Final Grade is `FG = 35% Quiz + 15% Midterm + 30% Final Exam + 20% average Assignment`, with status `PASS` if `FG > 50`, otherwise `FAIL`. After each student the program asks `Add another student? (y/n):`, and at the end it shows the number of students, passed, and failed.

#### 2.3.1 Java Program Code
```java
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
```

#### 2.3.2 Running Result / Screenshot Output

Two students, with one invalid Assignment 1 score (`101`) for the second student:

![Output Assignment 3](images/T3.png)

Boundary case where `FG` is exactly 50.0:

![Output Assignment 3 - boundary](images/T3_boundary.png)

#### 2.3.3 Analysis

The number of students is unknown in advance, so the whole input and calculation block is placed inside a `do-while` loop controlled by `choice`: it runs once and repeats while the answer is `y` or `Y`. The five assignment scores are added in a `for` loop and divided by 5 to get `avgAssignment`, which is passed to `calculateFinalGrade` together with Quiz, Midterm, and Final Exam. `determineStatus` then turns the `FG` into `PASS` or `FAIL`, and `main` updates `totalStudents`, `passedStudents`, and `failedStudents`.

| Student | Quiz / Mid / Final | Avg. Assignment | FG | Status |
| :--- | :--- | :---: | :---: | :---: |
| Andi | 80 / 70 / 90 | 80.0 | 81.5 | PASS |
| Budi | 40 / 30 / 20 | 30.0 | 30.5 | FAIL |
| Citra | 100 / 60 / 60 | 50.0 | 72.0 | PASS |
| Dewi | 50 / 50 / 50 | 50.0 | 50.0 | FAIL |

Andi: 0.35(80) + 0.15(70) + 0.30(90) + 0.20(80) = **81.5**. The Dewi row shows the boundary: `FG = 50.0` is **FAIL** because the condition is strictly `FG > 50`, not `>=`. The summary of the first run is 2 students, 1 passed, 1 failed.

---

## 3: INDEPENDENT TASKS

This jobsheet has no separate independent task. The three assignments in Section 2 are the tasks of the session.

---

## 4: CONCLUSION

In this session I reviewed 1D arrays, 2D arrays, and functions by solving three cases. In Assignment 1, a 1D array of size 5 was enough to hold one customer's test results. In Assignment 2, I used a 2D array `[employees][5]` because the data has two dimensions (employee and day), and I saw that the same array can be read row by row for employee totals and column by column for daily totals. Assignment 3 did not need an array for the students because the count is unknown, so a `do-while` loop with counters was the better choice.

Splitting the logic into functions (`calculateAverage`, `determineStatus`, `findMaxHours`, `determineOvertimeStatus`, `calculateFinalGrade`) made `main` shorter and easier to read, because `main` only handles input, output, and calling the functions. Each function also has one job and can be tested with a single input, such as the `FG = 50.0` boundary and the all-failed case that returns `0`.

---
