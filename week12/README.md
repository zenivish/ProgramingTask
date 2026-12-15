# LAB SHEET 9 - ONE-DIMENSIONAL ARRAYS

**Student Identity:**
* **Name:** Mohammad Wisnu
* **Student ID (NIM):** 264107020193
* **Class / Attendance No.:** TI 1I / 20

---

## 1: OBJECTIVES

The objectives of this lab are:

1. Students are able to understand the concept of one-dimensional arrays and how to declare, initialize, and access their elements in the Java programming language.
2. Students are able to write programs that use one-dimensional arrays to store and process data, including the use of `for` and foreach loops.
3. Students are able to apply arithmetic operations to array elements, such as calculating the total, average, highest value, and lowest value.
4. Students are able to apply simple searching and sorting algorithms to one-dimensional arrays.
5. Students are able to apply one-dimensional arrays to solve case studies that are relevant to campus life and everyday situations.

---

## 2: EXPERIMENT RESULTS & ANALYSIS

### 2.1 Experiment 1: Declaring, Initializing, Filling, and Displaying Array Elements

In this experiment I declared an `int` array with a capacity of 4 elements, filled each element one by one (5, 13, -7, 17), and displayed the contents in three ways: a `for` loop, a foreach loop, and `Arrays.toString()`. The goal is to see how indexes work, how `length` is used, and how the three display techniques differ.

#### 2.1.1 Java Program Code (`NumberArray20.java`)
```java
package week12;
import java.util.Arrays;

public class NumberArray20 {
    public static void main(String[] args) {

        int[] numbers = new int [4];

        numbers[0] = 5;
        numbers[1] = 13;
        numbers[2] = -7;
        numbers[3] = 17;

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Numbers[" + i + "] = " + numbers[i] );
        }

        for (int number : numbers) {
            System.out.println(number);
        }

        System.out.println(Arrays.toString(numbers));
    }
}
```

#### 2.1.2 Running Result / Output Screenshot
![Output Experiment 1](images/P1.png)

The program prints four lines in the `for` format, four lines from the foreach loop, and one line from `Arrays.toString()`: `[5, 13, -7, 17]`.

#### 2.1.3 Answers to Questions

* **Question 1:** If the elements of the `numbers` array are changed to 5.0, 12867, 7.5, 2000000, what happens? Why?
  * **Answer:** The program **fails to compile** with `error: incompatible types: possible lossy conversion from double to int` on the lines that assign `5.0` and `7.5` (2 errors). The values `12867` and `2000000` are valid `int` values, so they are not the problem. It happens because the array is declared as `int[]`, so every element can only hold an `int`. Java refuses to narrow a `double` to an `int` automatically, since the decimal part would be lost. The fix is to declare the array as `double[]`; the output then becomes `5.0`, `12867.0`, `7.5`, `2000000.0`.

  ![Compile error Question 1](images/P1_Q1.png)

* **Question 2:** Modify the program by initializing the array elements at the same time the array is declared.
  * **Answer:** The array is declared with `int[] numbers = { 5, 13, -7, 17 };`. The size (4) is determined automatically from the number of values, so `new int[4]` and the four separate assignments are no longer needed. The modified program is shown below together with Question 3 (file `NumberArray20Modifed.java`).

#### 2.1.4 Modified Program Code (`NumberArray20Modifed.java`)
```java
package week12;
import java.util.Arrays;

public class NumberArray20Modifed {
    public static void main(String[] args) {

        int[] numbers = { 5, 13, -7, 17 };

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i] + ", doubled = " + (numbers[i] * 2));
        }

        for (int number : numbers) {
            System.out.println(number);
        }

        System.out.println(Arrays.toString(numbers));
    }
}
```

#### 2.1.5 Modified Program Screenshot
![Output Experiment 1 modified](images/P1M.png)

* **Question 3:** Change the display statement to `System.out.println("numbers[" + i + "] = " + numbers[i] + ", doubled = " + (numbers[i] * 2));`. What is the output? Explain the statement.
  * **Answer:** The output is `numbers[0] = 5, doubled = 10`, `numbers[1] = 13, doubled = 26`, `numbers[2] = -7, doubled = -14`, and `numbers[3] = 17, doubled = 34`. The statement joins text and values with `+`. `numbers[i]` is the element at index `i`, and `(numbers[i] * 2)` multiplies it by 2 **inside parentheses** so that the multiplication is calculated first and only the result is joined to the text. The array itself is not changed, because only the displayed value is doubled.

* **Question 4:** If the condition in the `for` loop is changed to `i <= 4`, what is the output? Why?
  * **Answer:** The program prints the four valid lines (`Numbers[0]` to `Numbers[3]`) and then stops with `Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4`. The array has 4 elements, so the valid indexes are only 0 to 3. When `i` becomes 4, `numbers[4]` does not exist. This is a **runtime error**: the program compiles successfully and fails only while running.

  ![Runtime error Question 4](images/P1_Q4.png)

* **Question 5:** What is the difference between displaying an array with a `for` loop, a foreach loop, and `Arrays.toString()`? When should each be used?
  * **Answer:** The **`for` loop** gives access to the index `i`, so it is the most flexible: use it when the index is needed (for example to print `numbers[i]`), when modifying elements, or when comparing neighbouring elements such as `arr[i]` and `arr[i+1]`. The **foreach loop** is shorter and safer from index mistakes, but it gives only the value, not the index, and cannot be used to change the array contents: use it when I only need to read or display every element. **`Arrays.toString()`** prints the whole array on one line as `[5, 13, -7, 17]` without any loop: use it for quick checking or debugging of the array contents.

---

### 2.2 Experiment 2: SIAKAD Case Study - Entering Student Scores and Pass/Fail Status

This experiment simulates the Academic Information System (SIAKAD). The program stores 10 final scores in an array, then displays each score with its status: PASS if the score is greater than 70, otherwise FAIL.

#### 2.2.1 Java Program Code (`ScoreArray20.java`)
```java
package week12;
import java.util.Scanner;
public class ScoreArray20 {
    public static void main(String[] args) {
        
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < finalScores.length; i++){
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }
        for (int i = 0; i < finalScores.length; i++){
            String status =  (finalScores[i] > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + (i + 1) +": " + finalScores[i] + "(" + status + ")" );
        }
        input.close();
    }
}
```

#### 2.2.2 Running Result / Output Screenshot
Input used: 85, 60, 72, 90, 45, 78, 66, 95, 50, 71.

![Output Experiment 2](images/P2.png)

Result: students #1, #3, #4, #6, #8, and #10 are PASS; students #2, #5, #7, and #9 are FAIL.

#### 2.2.3 Answers to Questions

* **Question 1:** What does the condition `i < finalScores.length` mean?
  * **Answer:** The loop continues as long as the index `i` is smaller than the number of elements in the array. Because `finalScores.length` is 10 and indexes run from 0 to 9, the loop runs exactly **10 times** (`i` = 0 to 9). Using `<` (not `<=`) prevents `i` from reaching 10, which would cause an `ArrayIndexOutOfBoundsException`. Using `length` instead of the fixed number 10 also means the loop adjusts automatically if the array size changes.

* **Question 2:** Modify the program so that it displays only the scores of students who passed (score > 70). Explain the flow.
  * **Answer:** The modified program is `ScoreArray20Modif1.java` (below). The flow: (1) the first loop reads 10 scores into the array; (2) the second loop visits each element from index 0 to 9; (3) the `if (finalScores[i] > 70)` condition is checked for each element; (4) only when it is `true` is the line printed, otherwise the iteration prints nothing and moves on. With the sample data, only **6 lines** appear (students #1, #3, #4, #6, #8, #10); the students who failed are skipped but keep their original numbers.

#### 2.2.4 Modified Program Code - Question 2 (`ScoreArray20Modif1.java`)
```java
package week12;
import java.util.Scanner;
public class ScoreArray20Modif1 {
    public static void main(String[] args) {
        
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < finalScores.length; i++){
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }
        for (int i = 0; i < finalScores.length; i++){
            if (finalScores[i] > 70) {
            System.out.println("Student #" + (i + 1) +": " + finalScores[i] + "(PASS)" );   
            }
        }
        input.close();
    }
}
```

#### 2.2.5 Modified Program Screenshot - Question 2
![Output Experiment 2 Question 2](images/P2_Q2.png)

* **Question 3:** Change the loops in steps 4 and 5 from `for` to foreach. Can all parts be converted? Explain.
  * **Answer:** **Only the display loop (step 5) can be converted.** The input loop (step 4) cannot, because `finalScores[i] = input.nextInt();` must write to a specific index. In a foreach loop, the loop variable is only a **copy** of the element value, so assigning to it does not change the array. I tested this: a foreach that assigns `v = 99` to every element still leaves the array as `[0, 0, 0]`. The display loop only reads values, so it works with foreach, but the foreach has no index, so the student number must be tracked with a separate counter variable (`no`). The program is in `ScoreArray20Modif3.java`; the input stays as a regular `for` loop.

#### 2.2.6 Modified Program Code - Question 3 (`ScoreArray20Modif3.java`)
```java
package week12;
import java.util.Scanner;
public class ScoreArray20Modif3 {
    public static void main(String[] args) {

        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        // Input tetap memakai for biasa: foreach tidak punya indeks dan tidak bisa mengisi elemen
        for (int i = 0; i < finalScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }

        // Tampilan memakai foreach: nomor siswa dihitung dengan variabel penghitung
        int no = 1;
        for (int score : finalScores) {
            String status = (score > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + no + ": " + score + " (" + status + ")");
            no++;
        }
        input.close();
    }
}
```

#### 2.2.7 Modified Program Screenshot - Question 3
![Output Experiment 2 Question 3](images/P2_Q3.png)

* **Question 4:** Modify the program so that it also displays the number of students who passed and failed.
  * **Answer:** Two counters, `passCount` and `failCount`, start at 0. Inside the display loop, `passCount++` runs when the score is greater than 70, otherwise `failCount++` runs. After the loop, both totals are printed. With the sample data the result is **6 passed and 4 failed**, which adds up to the 10 students.

#### 2.2.8 Modified Program Code - Question 4 (`ScoreArray20Modif2.java`)
```java
package week12;
import java.util.Scanner;
public class ScoreArray20Modif2 {
    public static void main(String[] args) {
        
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < finalScores.length; i++){
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }
        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < finalScores.length; i++){
            String status =  (finalScores[i] > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + (i + 1) +": " + finalScores[i] + "(" + status + ")" );
            if (finalScores[i] > 70) {
                passCount++;
            } else {
                failCount++;
            }
        }
        System.out.println("Total pass student: " + passCount);
        System.out.println("Total fail student: " + failCount);

        input.close();
    }
}
```

#### 2.2.9 Modified Program Screenshot - Question 4
![Output Experiment 2 Question 4](images/P2_Q4.png)

---

### 2.3 Experiment 3: Arithmetic Operations on Arrays - Total, Average, Highest and Lowest Scores

This experiment continues the SIAKAD case study. The program reads 10 scores, accumulates the total inside the input loop, calculates the average, finds the highest and lowest scores using comparison variables, and determines the class grade category from the average (>= 85 EXCELLENT, >= 70 GOOD, otherwise NEEDS IMPROVEMENT).

#### 2.3.1 Java Program Code (`AverageScoreArray20.java`)
```java
package week12;
import java.util.Scanner;
public class AverageScoreArray20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] studentScore = new int[10];
        int total = 0;
        double average;

        for(int i = 0; i < studentScore.length; i++) {
            System.out.print("Enter the score for student #" +(i + 1) + ": ");
            studentScore[i] = input.nextInt();
            total += studentScore[i];
        }

        average = (double) total / studentScore.length;
        System.out.println("Total score: " + total);
        System.out.println("Average: " + average);

        int highest = studentScore[0];
        int lowest = studentScore[0];
        for (int i = 1; i < studentScore.length; i++) {
            if (studentScore[i] > highest) highest = studentScore[i];
            if (studentScore[i] < lowest) lowest = studentScore[i];
        }
        String grade = "";
        if (average >= 85) {
            grade = "EXCELENT";
        } else if (average >= 70) {
            grade = "GOOD";
        } else {
            grade = "NEEDS IMPROVEMENT";
        }

        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Class Grade: " + grade);
    }
}
```

#### 2.3.2 Running Result / Output Screenshot
Input used: 85, 60, 72, 90, 45, 78, 66, 95, 50, 71.

![Output Experiment 3](images/P3.png)

Result: total **712**, average **71.2**, highest **95**, lowest **45**, class grade **GOOD** (71.2 is at least 70 but below 85).

#### 2.3.3 Answers to Questions

* **Question 1:** Modify the code so that it displays the number of students who passed (score > 70).
  * **Answer:** A counter `passCount` is added and increased inside the input loop whenever `studentScore[i] > 70`. It is printed at the end as `Passed student: 6` for the sample data. The code is in `AverageScoreArray20Modif.java` below, together with Question 2.

* **Question 2:** Modify the program so that it accepts the number of array elements from user input.
  * **Answer:** The program first reads `n` and then creates the array with `new int[n]`. Because every loop and the average use `studentScore.length` instead of the fixed number 10, the total, average, highest, and lowest are still calculated correctly for any `n`. I tested it with `n = 10` and the sample data (same result as before, with `Passed student: 6`) and with `n = 3` and scores 80, 60, 90: total **230**, average **76.66666666666667**, highest **90**, lowest **60**, grade **GOOD**, passed **2**.

#### 2.3.4 Modified Program Code (`AverageScoreArray20Modif.java`)
```java
package week12;
import java.util.Scanner;
public class AverageScoreArray20Modif {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of student: ");
        int n = input.nextInt();
        
        int[] studentScore = new int[n];
        int total = 0;
        double average;
        int passCount = 0;

        for(int i = 0; i < studentScore.length; i++) {
            System.out.print("Enter the score for student #" +(i + 1) + ": ");
            studentScore[i] = input.nextInt();
            total += studentScore[i];
            if (studentScore[i] > 70) {
                passCount++;
            }
        }

        average = (double) total / studentScore.length;
        System.out.println("Total score: " + total);
        System.out.println("Average: " + average);

        int highest = studentScore[0];
        int lowest = studentScore[0];
        for (int i = 1; i < studentScore.length; i++) {
            if (studentScore[i] > highest) highest = studentScore[i];
            if (studentScore[i] < lowest) lowest = studentScore[i];
        }
        String grade = "";
        if (average >= 85) {
            grade = "EXCELENT";
        } else if (average >= 70) {
            grade = "GOOD";
        } else {
            grade = "NEEDS IMPROVEMENT";
        }

        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Class Grade: " + grade);
        System.out.println("Passed student: " + passCount);
    }
}
```

#### 2.3.5 Modified Program Screenshot
![Output Experiment 3 modified, n = 10](images/P3M.png)

![Output Experiment 3 modified, n = 3](images/P3M_n3.png)

* **Question 3:** Why is `(double) total / studentScores.length` used instead of `total / studentScores.length`?
  * **Answer:** Both `total` and `length` are `int`, so `total / length` is an **integer division** that drops the decimal part: `712 / 10` gives **71**, not 71.2 (and `230 / 3` gives 76 instead of 76.666...). The cast `(double) total` converts the total to `double` first, so the division becomes a decimal division and gives the exact average, **71.2**. The cast must be placed on `total` (or on the length) *before* the division; casting the finished result would be too late because the decimals are already lost.

---

### 2.4 Experiment 4: Simple Searching and Sorting

This experiment applies two basic algorithms to the score array `{78, 65, 90, 55, 88, 72}`: linear search (Part A) and bubble sort (Part B).

#### 2.4.1 Part A - Linear Search (`ScoreSearch20.java`)
```java
package week12;

public class ScoreSearch20 {
    public static void main(String[] args) {
        
        int [] scores = {78, 65, 90, 55, 88, 72};
        int key = 90;
        boolean found = false;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index: " + i);
                found = true;
                break;
                
            }
        }
        if (!found) {
            System.out.println("score: " + key + "Key not found.");
        }
    }
    
}
```

#### 2.4.2 Running Result / Output Screenshot - Part A
With `key = 90` the program prints `Score 90 was found at index: 2`. After changing `key` to 100 (a value that is not in the array) it prints `score: 100Key not found.`

![Output Part A, key = 90](images/P4A.png)

![Output Part A, key = 100](images/P4A_key100.png)

#### 2.4.3 Answers to Questions - Part A

* **Question 1:** Explain the meaning of the `break;` statement in the Part A code.
  * **Answer:** `break;` immediately stops the loop once the key is found. The remaining elements do not need to be checked because the search already has its answer. For `key = 90` the loop ends at index 2 after 3 comparisons instead of continuing through all 6 elements. Without `break`, the program would still give the right index here, but it would waste time, and if the key appeared twice it would print the message twice.

* **Question 2:** Modify Part A so that the program accepts the number of elements, the array contents, and the key as user input, then prints the index of the key.
  * **Answer:** The program first reads `n`, creates `scores = new int[n]`, fills it with a `for` loop, reads the `key`, and then runs the same linear search. I first made an intermediate version that only reads the key from the user (`ScoreSearch20Modif.java`), then the complete version that also reads the size and the contents (`ScoreSearch20Modif2.java`, shown with Question 3).

#### 2.4.4 Intermediate Modified Code - key from user (`ScoreSearch20Modif.java`)
```java
package week12;
import java.util.Scanner;
public class ScoreSearch20Modif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int [] scores = {78, 65, 90, 55, 88, 72};
        int key;
        boolean found = false;

        System.out.print("Enter key number: ");
        key = sc.nextInt();

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index: " + i);
                found = true;
                break;
                
            }
        }
        if (!found) {
            System.out.println("score " + key + " Key not found.");
        }
    }
    
}
```

![Output intermediate version, key = 90](images/P4A_M.png)

![Output intermediate version, key = 100](images/P4A_M_key100.png)

* **Question 3:** Modify Part A so that it displays "The value you are looking for was not found" in a more informative format when the key does not exist.
  * **Answer:** The not-found message now repeats the key and the number of elements that were searched: `The value you are looking for was not found: score 100 does not exist in the array of 5 elements.` This is more informative than the original `score: 100Key not found.`, which also lacks a space between the number and the text. When the key is found, the output is `Score 90 was found at index: 2`.

#### 2.4.5 Modified Program Code - Questions 2 and 3 (`ScoreSearch20Modif2.java`)
```java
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
```

#### 2.4.6 Modified Program Screenshot - Questions 2 and 3
Input: 5 elements (78, 65, 90, 55, 88), key 90, then a second run with key 100.

![Output Part A Question 2, key found](images/P4A_Q2.png)

![Output Part A Question 3, key not found](images/P4A_Q3.png)

#### 2.4.7 Part B - Bubble Sort (`ScoreSort20.java`)
```java
package week12;
import java.util.Arrays;
public class ScoreSort20 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - 1; j++) {
                if (scores[j] > scores[j + 1]) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(scores));
    }
}
```

#### 2.4.8 Running Result / Output Screenshot - Part B
The array `{78, 65, 90, 55, 88, 72}` becomes `[55, 65, 72, 78, 88, 90]`.

![Output Part B](images/P4B.png)

#### 2.4.9 Answers to Questions - Part B

* **Question 4:** Explain step by step how the bubble sort in Part B works, using the test data.
  * **Answer:** Bubble sort repeatedly compares two **adjacent** elements (`scores[j]` and `scores[j + 1]`) and swaps them when the left one is larger, using the temporary variable `temp`. After each pass of the outer loop, the largest remaining value has "bubbled" to the end. With `{78, 65, 90, 55, 88, 72}`:

    | Pass | Swaps made in the pass | Array after the pass |
    | :---: | :--- | :--- |
    | Start | - | `[78, 65, 90, 55, 88, 72]` |
    | 1 | 78↔65, 90↔55, 90↔88, 90↔72 (4 swaps) | `[65, 78, 55, 88, 72, 90]` |
    | 2 | 78↔55, 88↔72 (2 swaps) | `[65, 55, 78, 72, 88, 90]` |
    | 3 | 65↔55, 78↔72 (2 swaps) | `[55, 65, 72, 78, 88, 90]` |
    | 4 | none | `[55, 65, 72, 78, 88, 90]` |
    | 5 | none | `[55, 65, 72, 78, 88, 90]` |

    The array is already sorted after pass 3; passes 4 and 5 make no swaps. In total there are 5 passes (`scores.length - 1`) and 8 swaps. The jobsheet version of the inner loop uses `j < scores.length - 1 - i` because the last `i` elements are already in place, which gives 15 comparisons for 6 elements. My file uses `j < scores.length - 1` in every pass (25 comparisons); the result is the same, only with some extra comparisons.

* **Question 5:** Modify Part B so that it sorts from largest to smallest (descending).
  * **Answer:** Only the comparison needs to change: `scores[j] > scores[j + 1]` becomes `scores[j] < scores[j + 1]`, so a smaller element on the left is swapped to the right. The result is `[90, 88, 78, 72, 65, 55]`.

#### 2.4.10 Modified Program Code (`ScoreSort20Modif.java`)
```java
package week12;
import java.util.Arrays;
public class ScoreSort20Modif {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - 1; j++) {
                if (scores[j] < scores[j + 1]) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(scores));
    }
}
```

#### 2.4.11 Modified Program Screenshot
![Output Part B descending](images/P4B_Q5.png)

---

## 3: INDEPENDENT ASSIGNMENTS

- [x] **Assignment 1:** Managing Student Scores.
- [x] **Assignment 2:** Campus Cafe Ordering Application.

### 3.1 Assignment 1 - Managing Student Scores

The program asks for the number of scores, validates that it is greater than 0 (otherwise it prints an error message and stops), reads each score into an array, then prints the average, the highest and lowest scores, and every score with its PASS/FAIL status (PASS if greater than 70).

#### 3.1.1 Java Program Code (`Assignment1.java`)
```java
package week12;
import java.util.Scanner;
public class Assignment1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of student scores to input: ");
        int numberOfStudents = input.nextInt();
        if (numberOfStudents <= 0) {
            System.out.println("The number of students must be greater than 0.");
            input.close();
            return;
        }

        int[] studentScore = new int[numberOfStudents];
        int total = 0;

        for(int i = 0; i < studentScore.length; i++) {
            System.out.print("Enter the score for student #" +(i + 1) + ": ");
            studentScore[i] = input.nextInt();
            total += studentScore[i];
        }

        int highest = studentScore[0];
        int lowest = studentScore[0];
        for (int i = 1; i < studentScore.length; i++) {
            if (studentScore[i] > highest) highest = studentScore[i];
            if (studentScore[i] < lowest) lowest = studentScore[i];
        }

        double average = (double) total / studentScore.length;
        System.out.println("Average: " + average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Scores and status:");

        for (int i = 0; i < studentScore.length; i++) {
            String status = studentScore[i] > 70 ? "PASS" : "FAIL";
            System.out.println("Student #" + (i + 1) + ": " + studentScore[i] + " (" + status + ")");
        }
        
        input.close();
    }
}
```

#### 3.1.2 Running Result / Output Screenshot
Input: 10 scores (85, 60, 72, 90, 45, 78, 66, 95, 50, 71). Result: average **71.2**, highest **95**, lowest **45**, with 6 PASS and 4 FAIL. An input of 0 students prints `The number of students must be greater than 0.`

![Output Assignment 1](images/T1.png)

![Output Assignment 1, invalid input 0](images/T1_invalid.png)

### 3.2 Assignment 2 - Campus Cafe Ordering Application

The program stores the menu and prices in two parallel arrays, prints the menu, and then:

1. **Menu search:** reads a menu name and uses a linear search (case-insensitive with `equalsIgnoreCase`) to show its price, or tells the user the item is not available.
2. **Ordering:** reads the number of items; for each item it asks for a menu name and repeats the question until the name exists in the menu (validation). The ordered names are stored in `orderedItems`, a one-dimensional array separate from `menu`, and the prices in `orderedPrices`.
3. **Summary:** prints the numbered order list and the total cost.

#### 3.2.1 Java Program Code (`Assignment2.java`)
```java
package week12;
import java.util.Scanner;
public class Assignment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {
            "Fried Rice", "Fried Noodles", "Toast", "French Fries", 
            "Pulled Tea", "Cappuccino", "Chocolate Ice"
        };
        int[] prices = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("-- CAMPUS CAFE MENU --");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp " + prices[i]);
        }

        System.out.print("\nSearch menu item name: ");
        String searchKey = sc.nextLine();
        boolean isFound = false;

        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(searchKey)) {
                System.out.println("Menu found! " + menu[i] + " price is Rp " + prices[i]);
                isFound = true;
                break;
            }
        }
        if (!isFound) {
            System.out.println("Sorry, " + searchKey + " is not available on the menu.");
        }

        System.out.print("\nEnter the number of items to order: ");
        int itemCount = sc.nextInt();
        sc.nextLine();

        String[] orderedItems = new String[itemCount];
        int[] orderedPrices = new int[itemCount];
        int totalCost = 0;

        for (int i = 0; i < itemCount; i++) {
            while (true) {
                System.out.print("Select menu name for item #" + (i + 1) + ": ");
                String selectedMenu = sc.nextLine();
                int foundIndex = -1;

                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(selectedMenu)) {
                        foundIndex = j;
                        break;
                    }
                }

                if (foundIndex != -1) {
                    orderedItems[i] = menu[foundIndex];
                    orderedPrices[i] = prices[foundIndex];
                    totalCost += prices[foundIndex];
                    break;
                } else {
                    System.out.println("Invalid menu item! Please choose from the available menu list.");
                }
            }
        }

        System.out.println("\n=== ORDER SUMMARY ===");
        for (int i = 0; i < orderedItems.length; i++) {
            System.out.println( (i + 1) +". " + orderedItems[i] + " : Rp " + orderedPrices[i]);
        }
        System.out.println("---------------------");
        System.out.println("Total Cost        : Rp " + totalCost);

        sc.close();
    }
    
}
```

#### 3.2.2 Running Result / Output Screenshot
Test 1: search `toast` (found, Rp 10000), order 3 items: Fried Rice, cappuccino, Pulled Tea. The summary shows the names with the official menu spelling and **Total Cost Rp 41000** (15000 + 18000 + 8000).

![Output Assignment 2, normal order](images/T2.png)

Test 2: search `Sate` (not available), order 2 items: `Pizza` is rejected with `Invalid menu item! Please choose from the available menu list.` and the question is repeated; then Toast and French Fries are accepted. **Total Cost Rp 22000** (10000 + 12000).

![Output Assignment 2, not found and invalid item](images/T2_invalid.png)

---

## 4: CONCLUSION

In this lab I learned that a one-dimensional array stores many values of the same type in one variable and that every element is reached by its index, which always starts at 0. The mistakes I met directly were assigning a `double` to an `int[]` (a compile error) and using `i <= 4` on a 4-element array (an `ArrayIndexOutOfBoundsException` at runtime). From these two experiments I understood why the loop condition must use `i < array.length`.

I also practised the three common array operations. For aggregation, I accumulated the total inside the input loop and used the first element as the starting value of `highest` and `lowest`; the cast `(double) total` was necessary because integer division turns 712 / 10 into 71 instead of 71.2. For searching, linear search with `break` stopped at index 2 for the key 90. For sorting, bubble sort needed 3 effective passes and 8 swaps to sort six scores, and changing a single operator (`>` to `<`) reversed the order. I also saw that a foreach loop is good for reading values but cannot fill the array because it has no index.

The two assignments combined these techniques in realistic cases: the student score manager (input validation, average, highest, lowest, PASS/FAIL) and the campus cafe ordering program (linear search on the menu, input validation with a repeated question, separate arrays for the ordered items, and a total cost). Through them I understood that parallel arrays (`menu` and `prices`) work well when the data size is fixed, while a collection that keeps growing, such as an order list, would be better handled with an `ArrayList` in the next lab sheet.
