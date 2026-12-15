> [← Semester 1 Overview](../README.md) · [Main Archive](../../README.md)

# JOBSHEET 11 - 2-DIMENSIONAL ARRAYS

**Student Information:**

* **Name:** Mohammad Wisnu
* **Student ID:** 264107020193
* **Class / Attendance No.:** TI-1I / 20

---

## 1: PRACTICAL OBJECTIVES

The objectives of this practical session are:

1. Students are able to declare, instantiate, and initialize 2-dimensional arrays in Java.
2. Students are able to access and fill array elements using row and column indices.
3. Students are able to process 2-dimensional arrays using nested `for` loops and `foreach` loops.
4. Students are able to create jagged arrays with different lengths for each row.
5. Students are able to calculate row averages and column averages using a 2-dimensional array.

---

## 2: EXPERIMENT RESULTS AND ANALYSIS

### 2.1 Experiment 1: Declaration, Initialization, and Displaying a 2-Dimensional Array

This experiment uses a 2-dimensional `String` array to store audience names in a mini cinema. The array has 4 rows and 2 columns. It also explores array length, row and column indices, and the differences between `for` and `foreach` loops.

#### 2.1.1 Java Program Code

```java
package week13;

public class Cinema20 {
    public static void main(String[] args) {
        
        String[][] audience = new String[4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";

        System.out.println(audience.length);
        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);
    }
}
```

#### 2.1.2 Program Output / Screenshot

The program prints the number of rows (`4`) followed by the four rows of names.

![Output Experiment 1](images/P1.png)

#### 2.1.3 Answers to Questions / Reflection Questions

* **Question 1:** Must the elements of an array be filled in order, starting from index 0? Explain!
  * **Answer:** **No.** Array elements can be filled in any order as long as the index is valid. For example, `audience[2][1]` can be filled before `audience[0][0]`. Java accesses each element by its index, not by the order in which it was filled.

* **Question 2:** Temporarily comment out `audience[3][1] = "Hana";`, then compile and run again. What is printed for row 4 now? Explain using the default values of arrays.
  * **Answer:** Row 4 prints **`Gisel 	 null`**. The default value of an element in a `String` array is `null`. Because `audience[3][1]` is never assigned, it keeps this default value.

* **Question 3:** Why is it important to fill every element before the array is displayed?
  * **Answer:** Every element should be assigned so the displayed data is complete and meaningful. An unassigned element is displayed as its default value, which is `null` for a `String` array, and this can also cause a `NullPointerException` if the program calls a method on that element.

* **Question 4:** Explain the purpose of `audience.length` and `audience[0].length`!
  * **Answer:** `audience.length` returns the number of rows, which is **4**. `audience[0].length` returns the number of elements in the first row, which is **2**. Each row is itself an array, so every row has its own length, such as `audience[1].length`.

* **Question 5:** Do `audience[0].length`, `audience[1].length`, `audience[2].length`, and `audience[3].length` have the same value? Why?
  * **Answer:** Yes, all of them are **2**. The array was created with `new String[4][2]`, so every row is created with 2 columns.

* **Question 6:** Modify the code to display the length of every row using a `for` loop.
  * **Answer:** The following code (from `Cinema20Modif1.java`) displays the length of every row:

```java
for(int i  = 0; i < audience.length; i++) {
    System.out.println("Length of row " + (i + 1) + " : " + audience[i].length);
}
```

  * The output shows `Length of row 1 : 2` up to `Length of row 4 : 2`.

* **Question 7:** Modify the code to display the length of every row using a `foreach` loop.
  * **Answer:** The following code (from `Cinema20Modif2.java`) uses a `foreach` loop:

```java
for (String[] rowAudience : audience) {
    System.out.println("Row length: " + rowAudience.length);
}
```

  * The loop takes each row (a `String[]`) from `audience` and prints its length. Each row has 2 elements.

* **Question 8:** Add code to display the names in row 3 (index 2) using a `for` loop.
  * **Answer:** The following code (from `Cinema20Modif2.java`) displays the names in the third row:

```java
System.out.println("Audience in row 3: ");
for (int i = 0; i < audience[2].length; i++) {
    System.out.println(audience[2][i]);
}
```

  * The output is `Eka` and `Farhan`.

* **Question 9:** Modify the code in Question 8 to use a `foreach` loop.
  * **Answer:** The following code (from `Cinema20Modif3.java`) uses a `foreach` loop:

```java
System.out.println("Audience in row 3: ");
for (String name : audience[2]) {
    System.out.println(name);
}
```

  * The result is the same as in Question 8. The `foreach` loop takes each name from `audience[2]` directly, without an index.

* **Question 10:** Modify the code in Question 9 to display the audience of every row. Use `String.join()`.
  * **Answer:** The following code (from `Cinema20Modif4.java`) displays all audience names by row:

```java
for (int i = 0; i < audience.length; i++) {
    System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ",audience[i]));
}
```

  * The output is `Audience in row 1: Amin, Bena` up to `Audience in row 4: Gisel, Hana`. `String.join()` combines the names in one row into a single string separated by a comma and a space.

* **Question 11:** What are the advantages and disadvantages of a `foreach` loop compared to a `for` loop?
  * **Answer:** A `foreach` loop has simpler syntax and is easier to read when every element only needs to be read. However, it does not provide the index of an element, so it is less suitable when the program needs the index or needs to change elements by position. A normal `for` loop gives full control over the index, the start, the end, and the step.

* **Question 12:** What is the maximum row index of the array `audience`? Where does this value come from?
  * **Answer:** The maximum row index is **3**. The array has 4 rows and Java indices start from 0, so the maximum index is `audience.length - 1 = 4 - 1 = 3`. Accessing `audience[4]` throws `ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4`.

* **Question 13:** What is the maximum column index of the array `audience`? Is it the same for every row?
  * **Answer:** The maximum column index is **1**, because each row has 2 columns. It is the same for every row here because all rows have the same length. In a jagged array, the maximum column index can differ for each row, so it should be read from `array[i].length - 1`.

* **Question 14:** What does `String.join()` do? Explain the parameters it receives.
  * **Answer:** `String.join()` combines several strings into one string. Its first parameter is the delimiter (separator), and the next parameter is the group of strings to be combined (an array or several strings). In this program, `", "` is the delimiter and `audience[i]` provides the names in row `i`.

#### 2.1.4 Discussion Questions

* **Question 1:** What happens if `audience[1] = null;` is executed and then `audience[1].length` is called? Compare it with `audience[1][0] = null;`.
  * **Answer:** After `audience[1] = null;`, the second row no longer refers to an array, so calling `audience[1].length` throws **`NullPointerException`**. In contrast, `audience[1][0] = null;` only sets the first element of the second row to `null`. The row still exists, and `audience[1].length` still returns **2**.

* **Question 2:** Can `audience.length` change after the array has been created? What if a new row is needed?
  * **Answer:** No. The length of an array is fixed once it is created. If a new row is needed, a new larger array must be created and the old rows copied into it, or a collection such as `ArrayList` can be used.

* **Question 3:** Discuss the limitations of arrays in Java.
  * **Answer:** An array has a fixed size after creation, holds elements of one declared type, and accessing an invalid index throws an exception. Inserting or removing elements requires copying data. However, arrays are efficient when the number of elements is known, because index-based access is fast.

#### 2.1.5 Modified Program Code

The following is the final modified program (`Cinema20Modif4.java`) that displays the length of each row and the audience names in every row using `String.join()`.

```java
package week13;

public class Cinema20Modif4 {
    public static void main(String[] args) {
        
        String[][] audience = new String[4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";

        System.out.println(audience.length);
        for (String[] rowAudience : audience) {
            System.out.println("Row length: " + rowAudience.length);
        }
        
        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);

        for (int i = 0; i < audience.length; i++) {
            System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ",audience[i]));
        }


        
    }
}
```

#### 2.1.6 Modified Program Output / Screenshot

![Output Experiment 1 Modification](images/P1M.png)

---

### 2.2 Experiment 2: Scanner and Loops for Input and Output of a 2-Dimensional Array

This experiment uses `Scanner` to enter audience names and their seat positions (row and column) into a 2-dimensional array. The modified version is intended to add a menu, validate seat positions, check whether a seat is already occupied, and display empty seats as `***`.

#### 2.2.1 Java Program Code

```java
package week13;
import java.util.Scanner;
public class CinemaWithScanner20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col;
        String name, choice;
        String[][] audience = new String[4][2];

        while (true) {
            System.out.print("Enter name: ");
            name = sc.nextLine();
            System.out.print("Enter row: ");
            row = sc.nextInt();
            System.out.print("Enter coloumn: ");
            col = sc.nextInt();
            sc.nextLine();

            audience[row -1][col - 1] = name;

            System.out.print("Add another audience member? (y/n): ");
            choice = sc.nextLine();

            if (choice.equalsIgnoreCase("n")) {
                break;
            }   
        }
    }
}
```

#### 2.2.2 Program Output / Screenshot

The program only stores the data in the array, so the screen shows the input prompts only.

![Output Experiment 2](images/P2.png)

#### 2.2.3 Answers to Questions / Reflection Questions

* **Question 1:** Must the elements of an array be filled from `Scanner` in order, starting from index 0? Explain!
  * **Answer:** **No.** The user can enter data for any valid seat because the program uses the row and column input as indices. The program subtracts 1 from each input (`audience[row - 1][col - 1]`) because seat numbers start from 1 while Java indices start from 0.

* **Question 2:** Modify the program so that it shows a menu with three options: enter audience data, show the audience list, and exit.
  * **Answer:** The program can wrap the logic in a `do-while` loop that prints the menu and reads the choice, then uses a `switch` statement: case 1 reads name, row, and column; case 2 prints the array; case 3 ends the loop. The loop stops when the choice is 3.

* **Question 3:** Modify the program to handle a row or column number that does not exist.
  * **Answer:** Before accessing the array, the program must check that the row is between 1 and `audience.length`, and that the column is between 1 and `audience[row - 1].length`. Without this check, an invalid number such as row 5 throws `ArrayIndexOutOfBoundsException`. If the input is invalid, the program prints a warning and asks for the input again.

* **Question 4:** In menu 1, display a warning if the chosen seat is already taken, then ask for the row and column again.
  * **Answer:** A seat is taken when `audience[row - 1][col - 1] != null`. This check must come after the row and column validation. If the seat is taken, the program prints a warning and repeats the row and column input.

* **Question 5:** In menu 2, if a seat is empty (`null`), display `***` instead of `null`.
  * **Answer:** The program can use a conditional expression, for example `audience[i][j] == null ? "***" : audience[i][j]`, inside the nested loops that print the array.

#### 2.2.4 Modified Program Code

The file `CinemaWithScanner20Modif1.java` currently has the same content as `CinemaWithScanner20.java`: it does not yet contain the menu, the seat validation, the occupied-seat check, or the `***` display described in Questions 2-5. The code below is the file as submitted.

```java
package week13;
import java.util.Scanner;
public class CinemaWithScanner20Modif1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col;
        String name, choice;
        String[][] audience = new String[4][2];

        while (true) {
            System.out.print("Enter name: ");
            name = sc.nextLine();
            System.out.print("Enter row: ");
            row = sc.nextInt();
            System.out.print("Enter coloumn: ");
            col = sc.nextInt();
            sc.nextLine();

            audience[row -1][col - 1] = name;

            System.out.print("Add another audience member? (y/n): ");
            choice = sc.nextLine();

            if (choice.equalsIgnoreCase("n")) {
                break;
            }   
        }

        
    }
}
```

#### 2.2.5 Modified Program Output / Screenshot

![Output Experiment 2 Modification](images/P2M.png)

#### 2.2.6 Discussion Questions

* **Question 1:** If the user types letters at the row prompt, `nextInt()` throws an `InputMismatchException`. How should the program handle this input error?
  * **Answer:** The program should catch the exception with `try-catch`, or check the input first with `hasNextInt()`. It should print an error message, discard the invalid token (for example with `sc.next()`), and ask for the number again, so the program does not stop unexpectedly.

* **Question 2:** If the user decides the number of rows and columns at run time, which part of the code must change?
  * **Answer:** The array declaration must use the values entered by the user, for example `new String[numRows][numColumns]`. The validation limits and loops must use `audience.length` and `audience[i].length` instead of the fixed numbers 4 and 2.

* **Question 3:** Why can a 2-dimensional array not change its size after it is created?
  * **Answer:** A Java array gets a fixed length when it is instantiated, because its memory is allocated at that time. To use another size, the program must create a new array and copy the existing data, or use a dynamic collection such as `ArrayList`.

---

### 2.3 Experiment 3: 2-Dimensional Array with Rows of Different Lengths

This experiment introduces a jagged array: a 2-dimensional array in which each row can have a different number of elements. The program creates three rows with lengths of 5, 3, and 1.

#### 2.3.1 Java Program Code

```java
package week13;
import java.util.Scanner;
import java.util.Arrays;
public class Numbers20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        for(int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Length of rows " + (i + 1) + " : " + myNumbers[i].length);
        }

    }
    
}
```

#### 2.3.2 Program Output / Screenshot

The default value of every `int` element is 0, so the rows are printed as `[0, 0, 0, 0, 0]`, `[0, 0, 0]`, and `[0]`, followed by `Length of rows 1 : 5`, `Length of rows 2 : 3`, and `Length of rows 3 : 1`.

![Output Experiment 3](images/P3.png)

#### 2.3.3 Answers to Questions / Reflection Questions

* **Question 1:** What does `Arrays.toString()` do?
  * **Answer:** `Arrays.toString()` converts the elements of a one-dimensional array into a readable string, with the elements inside square brackets separated by commas, for example `[0, 0, 0]`.

* **Question 2:** In Code 16, `Arrays.toString()` is called on `myNumbers[i]`. Change the call to `Arrays.toString(myNumbers)`. What is displayed? Explain.
  * **Answer:** It prints a list of object references that start with **`[[I@`** followed by a hash code, instead of the numbers. `myNumbers` is a 2-dimensional array, so each of its elements is another `int[]`. `Arrays.toString()` only converts the elements of the outer array one level deep, so each inner array is printed as its type and identity (`[I@...`) rather than its contents.

* **Question 3:** Run `System.out.println(Arrays.deepToString(myNumbers));`. Compare the result with Code 16. Why is `deepToString()` needed for a 2-dimensional array?
  * **Answer:** It prints **`[[0, 0, 0, 0, 0], [0, 0, 0], [0]]`**, all rows in one line. Code 16 prints the same values one row per line because it calls `Arrays.toString()` once per row. `deepToString()` is needed because it goes through nested arrays recursively and prints their contents.

* **Question 4:** What is the default value of an array element of type `int`?
  * **Answer:** The default value is **`0`**. Java initializes every element of a new `int` array to zero.

* **Question 5:** Add code to display the length of each row.
  * **Answer:** The code in `Numbers20.java` is:

```java
for (int i = 0; i < myNumbers.length; i++) {
    System.out.println("Length of rows " + (i + 1) + " : " + myNumbers[i].length);
}
```

  * The output shows that row 1 has 5 elements, row 2 has 3, and row 3 has 1.

* **Question 6:** The array `myNumbers` has a different length for each row. Can the length of an array be changed after it has been instantiated? Explain.
  * **Answer:** No. The length of an array cannot change after instantiation. However, a 2-dimensional array is an array of row arrays, so a row can be **replaced** by a new array with a different length. This changes the row, not the length of the array that was already created, and the number of rows stays the same.

* **Question 7:** After instantiation, run `myNumbers[0] = new int[7];`, then print `myNumbers.length` and `myNumbers[0].length`. Which value changes? Why?
  * **Answer:** `myNumbers.length` stays **3**, while `myNumbers[0].length` changes from 5 to **7**. Only the first row is replaced by a new array with 7 elements, and the outer array still has 3 rows.

#### 2.3.4 Discussion Questions

* **Question 1:** Why does `myNumbers[0][0]` change after running `int[][] copy = myNumbers; copy[0][0] = 99;`?
  * **Answer:** The assignment `copy = myNumbers` copies only the **reference**, not the contents. Both variables point to the same outer array and the same row arrays, so changing an element through `copy` also changes it when read through `myNumbers`. In the test, `myNumbers[0][0]` became **99**.

* **Question 2:** What is the difference from copying the values one by one with a loop?
  * **Answer:** Copying with `copy = myNumbers` creates a second name for the same array. Copying value by value into newly created arrays creates independent arrays, so changing one copy does not affect the other.

* **Question 3:** If you want to copy a 2-dimensional array correctly, what would the copying code look like? Is `clone()` enough?
  * **Answer:** A deep copy creates a new outer array and a new array for every row, then copies each element:

```java
int[][] copy = new int[myNumbers.length][];

for (int i = 0; i < myNumbers.length; i++) {
    copy[i] = new int[myNumbers[i].length];

    for (int j = 0; j < myNumbers[i].length; j++) {
        copy[i][j] = myNumbers[i][j];
    }
}
```

  * `myNumbers.clone()` is **not enough**. It copies only the outer array, so the row arrays are still shared: in the test, changing `c2[0][0]` through the clone also changed `myNumbers[0][0]`. After the deep copy above, changing `deep[0][0]` did not change `myNumbers[0][0]`.

---

### 2.4 Experiment 4: SIAKAD Case Study

This experiment applies a 2-dimensional array to an academic information system. The program stores the scores of 4 students in 3 courses, calculates the average score of each student, and calculates the average score of each course.

#### 2.4.1 Java Program Code

```java
package week13;
import java.util.Scanner;
public class SIAKAD20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] scores = new int[4][3];

        for(int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores student no. " + (i + 1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + (" : "));
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }
            System.out.println("Average score: " + totalPerStudent / scores[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Average score of each course:");

        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {
            totalPerCourse += scores[i][j];
            }

            System.out.println("Course " + (j + 1) + ": " + totalPerCourse /
            scores.length);
        }
    }
}
```

#### 2.4.2 Program Output / Screenshot

![Output Experiment 4](images/P4.png)

#### 2.4.3 Answers to Questions / Reflection Questions

* **Question 1:** What if the number of students and the number of courses change? Modify the SIAKAD program so that both numbers can be decided while the program runs.
  * **Answer:** The program asks the user for the number of students and courses with `Scanner`, then creates the array with `new int[numStudent][numCourse]`. All loops use `scores.length` and `scores[i].length`, so they adapt to the entered sizes. The result is in Section 2.4.4.

#### 2.4.4 Modified Program Code

```java
package week13;
import java.util.Scanner;
public class SIAKAD20Modif1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numStudent, numCourse;

        System.out.print("Enter the number of student: ");
        numStudent = sc.nextInt();
        System.out.print("Enter the number of course: ");
        numCourse = sc.nextInt();

        int[][] scores = new int[numStudent][numCourse];

        for(int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores student no. " + (i + 1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + (" : "));
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }
            System.out.println("Average score: " + totalPerStudent / scores[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Average score of each course:");

        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {
            totalPerCourse += scores[i][j];
            }

            System.out.println("Course " + (j + 1) + ": " + totalPerCourse /
            scores.length);
        }
    }
}
```

#### 2.4.5 Modified Program Output / Screenshot

![Output Experiment 4 Modification](images/P4M.png)

#### 2.4.6 Discussion Questions

* **Question 1:** In Code 20, `totalPerStudent` is declared inside the outer loop. What happens if you move the declaration outside the loop? Explain with an example of scores.
  * **Answer:** If `totalPerStudent` is declared outside the outer loop and is not reset, the total of the previous student carries over to the next student. For example, if student 1 has a total of 240 and student 2 has a total of 180, student 2 would get 420 and a wrong average of 140 instead of 60. Declaring it inside the loop resets it to 0 for each student.

* **Question 2:** If some scores have not been entered yet (they hold the default value 0), how does this affect the average? Should the program distinguish "not entered" from a score of 0?
  * **Answer:** A missing score counts as 0 and lowers the average, because the division still uses the full number of courses. When data can be incomplete, the program should distinguish "not entered" from a real 0, for example by using a separate marker value or by counting how many scores were actually entered and dividing by that count.

---

## 3: INDEPENDENT ASSIGNMENT

### 3.1 Assignment 1: Survey Data and Average Scores

This assignment implements a survey program with 10 respondents and 6 questions. Each answer must be from 1 to 5. The program stores all answers in a 2-dimensional array and calculates the average score for each respondent, each question, and the whole survey.

#### 3.1.1 Java Program Code

```java
package week13;
import java.util.Scanner;
public class Assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] surveyData = new int[10][6];
        double totalSurvey = 0;

        for (int i = 0; i < surveyData.length; i++) {
            System.out.println("Enter data for respondent. " + (i + 1));
            
            for (int j = 0; j < surveyData[i].length; j++) {
                do {
                    System.out.print("Enter the answer for question " + (j + 1) + ("(1-5): "));
                    surveyData[i][j] = sc.nextInt();

                    if (surveyData[i][j] < 1 || surveyData[i][j] > 5) {
                        System.out.println("invalid input! please enter 1-5.");
                    } 
                } while (surveyData[i][j] < 1 || surveyData[i][j] > 5);

                totalSurvey += surveyData[i][j];
            }
        }

        System.out.println("\n=== AVERAGE SCORE PER RESPONDENT ===");

        for (int i = 0; i < surveyData.length; i++) {
            int sum = 0;

            for (int j = 0; j < surveyData[i].length; j++) {
                sum += surveyData[i][j];
            }

            double average = (double) sum / 6;
            System.out.println("Respondent: " + (i + 1) + average);
        }

        System.out.println("\n=== AVERAGE SCORE PER QUESTION ===");

        for (int j = 0; j < 6; j++) {
            int sum = 0;

            for (int i = 0; i < surveyData.length; i++) {
                sum += surveyData[i][j];
            }

            double average = (double) sum / 10;
            System.out.println("Question: " + (j + 1) + average);
        }

        double overallAverage = (double) totalSurvey / 60;

        System.out.println("\n=== OVERALL AVERAGE SCORE ===");
        System.out.print("Overall Average: %.2f%n" + overallAverage);

        sc.close();
    }
}
```

#### 3.1.2 Program Output / Screenshot

![Output Assignment 1](images/T1.png)

#### 3.1.3 Program Analysis

1. The array `surveyData` (10 Ã— 6) stores the respondents in rows and the questions in columns.
2. The nested `for` loops read the six answers of each respondent from `Scanner`.
3. The `do-while` loop repeats the input while the answer is below 1 or above 5, so only values from 1 to 5 are stored.
4. Every accepted answer is added to `totalSurvey`, which is used for the overall average.
5. The per-respondent loop adds the six answers in each row and divides the sum by 6.
6. The per-question loop adds the ten answers in each column and divides the sum by 10.
7. The overall average is `totalSurvey` divided by 60 (10 respondents Ã— 6 questions).

---

## 4: CONCLUSION

In this jobsheet, I learned how to use 2-dimensional arrays in Java to store and process data in rows and columns. I practiced declaring and initializing arrays, accessing elements with row and column indices, and displaying data with nested loops. I also compared `for` and `foreach` loops and used `String.join()` to print a whole row.

I learned that unassigned elements keep their default values (`null` for `String`, `0` for `int`), that jagged arrays let each row have its own length, and that `Arrays.toString()` and `Arrays.deepToString()` behave differently on 2-dimensional arrays. I also learned that `copy = array` only copies the reference and that `clone()` is not a deep copy for 2-dimensional arrays. In Experiment 2, I practiced reading seat positions with `Scanner` and converting them to array indices.

In Experiment 4 and the independent assignment, I applied nested loops to calculate averages per row, per column, and overall, and used a `do-while` loop to validate input from 1 to 5. Overall, this jobsheet improved my understanding of 2-dimensional arrays and how they solve practical problems in Java.

---

## 5: REFLECTION

* **Question 1:** Name two real-world situations that can be modeled with a 2-dimensional array, and explain what the rows and columns represent.
  * **Answer:** The first is a cinema seating system: rows represent seat rows and columns represent seat positions in each row. The second is a student score system: rows represent students and columns represent courses.

* **Question 2:** What is the main difference between a square 2-dimensional array and a jagged array? Give one example use case for each.
  * **Answer:** A square array has the same number of rows and columns, and every row has the same length; an example is a 3 Ã— 3 matrix used in mathematical calculations. A jagged array has rows of different lengths; an example is storing the students of several classes where each class has a different number of students.

* **Question 3:** In which part of this jobsheet did you make index mistakes most often? How can you prevent them?
  * **Answer:** Index mistakes are most likely when converting the seat numbers typed by the user (starting from 1) into Java indices (starting from 0) in Experiment 2. I can prevent them by subtracting 1 consistently, checking the valid range before accessing an element, and using `array.length` and `array[i].length` in loop conditions instead of fixed numbers.
