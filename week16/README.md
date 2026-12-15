# JOBSHEET 14 - RECURSIVE FUNCTIONS

**Student Identity:**
* **Name:** Mohammad Wisnu
* **Student ID (NIM):** 264107020193
* **Class / Attendance No.:** TI 1I / 20

---

## 1: OBJECTIVES

The objectives of this practical work are:

1. Students are able to understand the concept of recursive functions.
2. Students are able to implement recursive functions in program code.

---

## 2: EXPERIMENT RESULTS & ANALYSIS

### 2.1 Experiment 1: Factorial Function Using Recursion and Iteration

In this experiment, I created a program that calculates the factorial of a number in two ways: with a recursive function that calls itself until it reaches the base case, and with an iterative function that uses a `for` loop. Comparing both shows how the same result can be produced by two different execution flows.

> Note: in my source file the two functions are named `factorialRecrusive()` and `factorilLiterative()`. In the explanations below I refer to them by the names used in the jobsheet, `factorialRecursive()` and `factorialIterative()`.

#### 2.1.1 Java Program Code

File: `Experiment1.java`

```java
package week16;

public class Experiment1 {
    static int factorialRecrusive(int n) {
        if (n == 0) {
            return(1);
        } else {
            return (n * factorialRecrusive(n - 1));
        }
    }

    static int factorilLiterative(int n) {
        int factor = 1;
        for (int i = n; i >= 1; i--) {
            factor = factor * i;
        }
        return factor;
    }

    public static void main(String[] args) {
        System.out.println(factorialRecrusive(2));
        System.out.println(factorilLiterative(5));
    }




}
```

#### 2.1.2 Running Result / Screenshot

The program prints `2` (the recursive function called with `n = 2`, so `2 * 1 = 2`) and `120` (the iterative function called with `n = 5`, so `5 * 4 * 3 * 2 * 1 = 120`).

![Output of Experiment 1](images/P1.png)

#### 2.1.3 Answers to the Questions

* **Question 1:** What is a recursive function? Point out the Base Case and the Recursion Call in `factorialRecursive()`, and explain the purpose of each.
  * **Answer:** A recursive function is a function that **calls itself** to solve a smaller version of the same problem, and keeps doing so until it reaches a case that can be answered directly.
    * **Base Case:** `if (n == 0) { return (1); }`. Its purpose is to **stop the recursion** by returning a known value (`0! = 1`) without calling the function again. Without it the calls would never end.
    * **Recursion Call:** `return (n * factorialRecursive(n - 1));`. Its purpose is to **break the problem into a smaller one** (`n!` becomes `n * (n-1)!`). Because the argument decreases by 1 on every call, it always moves toward the base case.

* **Question 2:** Run the program with n = 0, 1, and 5. Compare the results of `factorialRecursive()` and `factorialIterative()`. Explain the difference in the execution flow of the two functions.
  * **Answer:** Both functions give **the same results** for every input. To run them with these inputs I used a small test program, `Experiment1Q2.java`, that reads `n` from the keyboard and prints both results.

    File: `Experiment1Q2.java`

    ```java
    package week16;
    import java.util.Scanner;

    public class Experiment1Q2 {
        static int factorialRecursive(int n) {
            if (n == 0) {
                return (1);
            } else {
                return (n * factorialRecursive(n - 1));
            }
        }

        static int factorialIterative(int n) {
            int factor = 1;
            for (int i = n; i >= 1; i--) {
                factor = factor * i;
            }
            return factor;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter n: ");
            int n = sc.nextInt();
            System.out.println("factorialRecursive(" + n + ") = " + factorialRecursive(n));
            System.out.println("factorialIterative(" + n + ") = " + factorialIterative(n));
        }
    }
    ```

    | n | `factorialRecursive(n)` | `factorialIterative(n)` |
    | :---: | :---: | :---: |
    | 0 | 1 | 1 |
    | 1 | 1 | 1 |
    | 5 | 120 | 120 |

    ![Output n = 0](images/P1_Q2_n0.png)
    ![Output n = 1](images/P1_Q2_n1.png)
    ![Output n = 5](images/P1_Q2_n5.png)

    The execution flow is different. The **recursive** function calls itself, so for `n = 5` there are **6 calls** (`n = 5, 4, 3, 2, 1, 0`). Each call has to wait on the call stack, because its multiplication (`n * ...`) can only be done after the deeper call returns, so the multiplications happen in reverse order while the calls return. For `n = 0` it reaches the base case immediately. The **iterative** function is called only **once**: it uses one variable, `factor`, and a `for` loop that multiplies it by `i` from `n` down to `1` (5 iterations for `n = 5`). It needs no extra stack frames, and for `n = 0` the loop condition `i >= 1` is false from the start, so it simply returns the initial value `1`.

* **Question 3:** Without running the program, write out the trace of the expansion phase and the substitution phase for the call `factorialRecursive(4)`. Then run the program to check your result.
  * **Answer:**

    Expansion phase (the calls go deeper until the base case):

    ```
    4 * factorialRecursive(3)
        3 * factorialRecursive(2)
            2 * factorialRecursive(1)
                1 * factorialRecursive(0)
                    return 1        (Base Case, n = 0)
    ```

    Substitution phase (the results are returned and substituted back):

    ```
                return 1 * 1 = 1
            return 2 * 1 = 2
        return 3 * 2 = 6
    return 4 * 6 = 24
    ```

    Running `Experiment1Q2.java` with `n = 4` prints `factorialRecursive(4) = 24`, which matches my trace.

    ![Output n = 4](images/P1_Q3.png)

* **Question 4:** Change the Recursion Call from `factorialRecursive(n-1)` to `factorialRecursive(n+1)`, then run the program with n = 5. Explain why a `StackOverflowError` occurs, and fix the program code.
  * **Answer:** The program throws **`java.lang.StackOverflowError`**.

    File: `Experiment1Q4Error.java`

    ```java
    package week16;

    public class Experiment1Q4Error {
        static int factorialRecursive(int n) {
            if (n == 0) {
                return (1);
            } else {
                return (n * factorialRecursive(n + 1));
            }
        }

        public static void main(String[] args) {
            System.out.println(factorialRecursive(5));
        }
    }
    ```

    ![Output with n+1 (error)](images/P1_Q4_Error.png)

    The error occurs because with `n + 1` the argument becomes `5, 6, 7, 8, ...`, so it moves **away** from the base case `n == 0` and never reaches it. The recursion has no end, and every call adds a new stack frame to the call stack that is never removed. When the memory of the stack is full, the JVM throws `StackOverflowError`.

    The fix is to change the recursion call back to `factorialRecursive(n - 1)`, so the argument decreases until it reaches the base case:

    File: `Experiment1Q4Fixed.java`

    ```java
    package week16;

    public class Experiment1Q4Fixed {
        static int factorialRecursive(int n) {
            if (n == 0) {
                return (1);
            } else {
                return (n * factorialRecursive(n - 1));
            }
        }

        public static void main(String[] args) {
            System.out.println(factorialRecursive(5));
        }
    }
    ```

    The fixed program prints `120`.

    ![Output after the fix](images/P1_Q4_Fixed.png)

---

### 2.2 Experiment 2: Power Function Using Recursion

In this experiment, I created a program that calculates a number raised to a power (`x` to the power `y`) using a recursive function. The function multiplies `x` by itself `y` times by calling itself with the exponent reduced by 1 each time.

#### 2.2.1 Java Program Code

File: `Experiment2.java`

```java
package week16;
import java.util.Scanner;
public class Experiment2 {
    static int calculatePower(int x, int y) {
        if ( y == 0) {
            return(1);
        } else {
            return (x * calculatePower(x, y - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number to calculate: ");
        int number = sc.nextInt();
        System.out.print("Exponent: ");
        int exponent = sc.nextInt();
        System.out.println(calculatePower(number, exponent));

    }

}
```

#### 2.2.2 Running Result / Screenshot

Running the program with `Number to calculate: 2` and `Exponent: 5` prints `32`.

![Output of Experiment 2](images/P2.png)

#### 2.2.3 Answers to the Questions

* **Question 1:** In Experiment2, explain when the recursive calls of the `calculatePower()` function stop. Point out the Base Case and the Recursion Call in this function.
  * **Answer:** The recursive calls stop when the exponent becomes **`y == 0`**.
    * **Base Case:** `if (y == 0) { return (1); }`. It returns `1` without calling the function again, because any number raised to the power 0 is 1.
    * **Recursion Call:** `return (x * calculatePower(x, y - 1));`. It multiplies `x` by the result of the same calculation with the exponent reduced by 1, so `y` gets closer to 0 on each call.

    For `calculatePower(2, 5)` there are 6 calls (`y = 5, 4, 3, 2, 1, 0`), and the calls stop at `y = 0`.

* **Question 2:** Predict the results of the calls `calculatePower(5,0)` and `calculatePower(0,5)`, then run the program to check your answers. Explain the results.
  * **Answer:** My predictions were **`calculatePower(5,0) = 1`** and **`calculatePower(0,5) = 0`**. The program confirms both.

    | Call | Input (number, exponent) | Output |
    | :--- | :---: | :---: |
    | `calculatePower(5,0)` | `5`, `0` | `1` |
    | `calculatePower(0,5)` | `0`, `5` | `0` |

    ![Output calculatePower(5,0)](images/P2_Q2a.png)
    ![Output calculatePower(0,5)](images/P2_Q2b.png)

    For `calculatePower(5,0)`, `y == 0` is true from the first call, so the base case returns `1` immediately. For `calculatePower(0,5)`, the calls expand to `0 * 0 * 0 * 0 * 0 * 1`, and since every factor is 0 the final result is `0`.

* **Question 3:** Add program code to print the power calculation series. Example: `calculatePower(2,5)` prints 2x2x2x2x2x1 = 32.
  * **Answer:** I added a recursive function `powerSeries()` that builds the series as a `String` with the same base case and recursion call structure as `calculatePower()`. The program prints the series followed by the result (the code is in section 2.2.4 below). For `2` and `5` the output is `2x2x2x2x2x1 = 32`.

* **Question 4:** Create a function `calculatePowerIterative()` for comparison. Test both functions using the same input and compare the results.
  * **Answer:** I created `calculatePowerIterative()` using a `for` loop that multiplies `result` by `x` a total of `y` times (the code is in section 2.2.4 below). Testing both functions with the same inputs gives the same results:

    | Input (number, exponent) | Recursive | Iterative | Same? |
    | :---: | :---: | :---: | :---: |
    | `2`, `5` | 32 | 32 | Yes |
    | `5`, `0` | 1 | 1 | Yes |
    | `0`, `5` | 0 | 0 | Yes |

    The result is the same, but the flow is different: the recursive version makes `y + 1` calls and keeps them on the call stack, while the iterative version uses a single call with `y` loop iterations.

#### 2.2.4 Modified Program Code

File: `Experiment2Modification.java`

```java
package week16;
import java.util.Scanner;

public class Experiment2Modification {
    static int calculatePower(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * calculatePower(x, y - 1));
        }
    }

    // Builds the power series, e.g. x = 2, y = 5 -> "2x2x2x2x2x1"
    static String powerSeries(int x, int y) {
        if (y == 0) {
            return "1";
        } else {
            return x + "x" + powerSeries(x, y - 1);
        }
    }

    static int calculatePowerIterative(int x, int y) {
        int result = 1;
        for (int i = 1; i <= y; i++) {
            result = result * x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number to calculate: ");
        int number = sc.nextInt();
        System.out.print("Exponent: ");
        int exponent = sc.nextInt();

        int recursiveResult = calculatePower(number, exponent);
        int iterativeResult = calculatePowerIterative(number, exponent);

        System.out.println("Recursive : " + powerSeries(number, exponent) + " = " + recursiveResult);
        System.out.println("Iterative : " + iterativeResult);
        System.out.println("Same result? " + (recursiveResult == iterativeResult));
    }
}
```

#### 2.2.5 Running Result / Screenshot of the Modification

![Output of Experiment 2 modification](images/P2M.png)

---

### 2.3 Experiment 3: Investment Balance Calculation Using Recursion

In this experiment, I created a program that calculates the balance of an investor after earning an 11% profit per year for several years. The yearly profit is turned into a single multiplication, `1.11 * balance`, and the recursion repeats it once for every year.

#### 2.3.1 Java Program Code

File: `Experiment3.java`

```java
package week16;
import java.util.Scanner;
public class Experiment3 {
    static double calculateProfit(double balance, int years) {
        if (years == 0 ) {
            return (balance);
        } else {
            return (1.11 * calculateProfit(balance, years - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Initial balance amount: ");
        double initialBalance = sc.nextDouble();
        System.out.print("Investment duration (years): ");
        int years = sc.nextInt();

        System.out.println("Balance after " + years + " years: ");
        System.out.println(calculateProfit(initialBalance, years));
    }

}
```

#### 2.3.2 Running Result / Screenshot

Running the program with an initial balance of `100000` and a duration of `3` years prints `136763.10000000003`.

![Output of Experiment 3](images/P3.png)

#### 2.3.3 Answers to the Questions

* **Question 1:** In Experiment3, point out the Base Case and the Recursion Call in the `calculateProfit()` function, and explain the purpose of each.
  * **Answer:**
    * **Base Case:** `if (years == 0) { return (balance); }`. When there are no years left, no more profit is added, so the function returns the balance as it is and the recursion stops.
    * **Recursion Call:** `return (1.11 * calculateProfit(balance, years - 1));`. The balance after `n` years is 1.11 times the balance after `n - 1` years, so each call adds one year of 11% profit and reduces `years` by 1 toward the base case.

* **Question 2:** Write out the trace of the expansion phase and the substitution phase for the call `calculateProfit(100000,3)`, then run the program to check the result.
  * **Answer:**

    Expansion phase:

    ```
    1.11 * calculateProfit(100000, 2)
        1.11 * calculateProfit(100000, 1)
            1.11 * calculateProfit(100000, 0)
                return 100000        (Base Case, years = 0)
    ```

    Substitution phase:

    ```
            return 1.11 * 100000 = 111000
        return 1.11 * 111000 = 123210
    return 1.11 * 123210 = 136763.1
    ```

    The manual result is **136763.1**. The program prints `136763.10000000003` (see the screenshot in section 2.3.2). The tiny difference at the end comes from the way `double` stores decimal numbers like `1.11` in binary, which cannot be represented exactly, so the value is the same for practical purposes.

* **Question 3:** Predict the results of the calls `calculateProfit(100000,0)` and `calculateProfit(100000,1)`, then verify them by running the program.
  * **Answer:** My predictions were **`100000`** for `calculateProfit(100000,0)` (the base case returns the balance directly) and **`111000`** for `calculateProfit(100000,1)` (`1.11 * 100000`). The program shows:

    | Call | Input (balance, years) | Output |
    | :--- | :---: | :---: |
    | `calculateProfit(100000,0)` | `100000`, `0` | `100000.0` |
    | `calculateProfit(100000,1)` | `100000`, `1` | `111000.00000000001` |

    ![Output calculateProfit(100000,0)](images/P3_Q3a.png)
    ![Output calculateProfit(100000,1)](images/P3_Q3b.png)

    The values match my predictions. They are shown as `100000.0` because the return type is `double`, and `111000.00000000001` has the same floating-point rounding detail as in the previous question.

* **Question 4:** Modify the `calculateProfit()` function so that the profit percentage becomes an additional parameter. Test the program with an initial balance of Rp100,000, profit percentages of 5% and 10%, and an investment duration of 3 years. Compare the results.
  * **Answer:** I added a third parameter, `profitPercent`, and replaced the fixed `1.11` with `(1 + profitPercent / 100)` (the code is in section 2.3.4 below). The test results are:

    | Initial balance | Profit percentage | Duration | Final balance |
    | :---: | :---: | :---: | :---: |
    | Rp100,000 | 5% | 3 years | Rp115,762.5 |
    | Rp100,000 | 10% | 3 years | Rp133,100 (printed as `133100.00000000003`) |

    ![Output with 5%](images/P3M_5.png)
    ![Output with 10%](images/P3M_10.png)

    Doubling the percentage from 5% to 10% gives a total profit of Rp33,100 instead of Rp15,762.5, about **2.1 times** as much, not exactly 2 times. This happens because the profit is compounded: each year's profit is calculated from a balance that already includes the previous profits.

#### 2.3.4 Modified Program Code

File: `Experiment3Modification.java`

```java
package week16;
import java.util.Scanner;

public class Experiment3Modification {
    static double calculateProfit(double balance, int years, double profitPercent) {
        if (years == 0) {
            return (balance);
        } else {
            return ((1 + profitPercent / 100) * calculateProfit(balance, years - 1, profitPercent));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Initial balance amount: ");
        double initialBalance = sc.nextDouble();
        System.out.print("Profit percentage (%): ");
        double profitPercent = sc.nextDouble();
        System.out.print("Investment duration (years): ");
        int years = sc.nextInt();

        System.out.println("Balance after " + years + " years with " + profitPercent + "% profit: ");
        System.out.println(calculateProfit(initialBalance, years, profitPercent));
    }
}
```

---

## 3: INDEPENDENT ASSIGNMENTS

The following assignments were completed in this jobsheet:

- [x] **Assignment 1:** Sum of the first N numbers using a recursive and an iterative function (even attendance number).
- [x] **Assignment 2:** Final price after tiered 10% discounts using a recursive function.

### 3.1 Assignment 1: Sum of the First N Even Numbers

My attendance number is 20 (an even number), so the program calculates the sum of the first N even numbers (2 + 4 + 6 + 8 + ...). The recursive function `sumEvenRecursive()` has the base case `n == 0` (returns 0), and in the recursion call it first calls itself with `n - 1`, then adds the term `2 * n`. The terms are printed while the calls return, so the series appears in ascending order. The iterative function `sumEvenIterative()` does the same with a `for` loop from 1 to N. For `N = 5`, both functions print `2 + 4 + 6 + 8 + 10 = 30`, so the results are the same.

File: `Assignment1.java`

```java
package week16;
import java.util.Scanner;

// Attendance number 20 (even) -> sum of the first N even numbers (2 + 4 + 6 + 8 + ...)
public class Assignment1 {
    // Recursive: prints each term while the calls return (substitution phase) and returns the total
    static int sumEvenRecursive(int n) {
        if (n == 0) {
            return (0);
        } else {
            int sum = sumEvenRecursive(n - 1);
            int term = 2 * n;
            if (n > 1) {
                System.out.print(" + ");
            }
            System.out.print(term);
            return (sum + term);
        }
    }

    static int sumEvenIterative(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            int term = 2 * i;
            if (i > 1) {
                System.out.print(" + ");
            }
            System.out.print(term);
            sum = sum + term;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("Recursive:");
        int recursiveTotal = sumEvenRecursive(n);
        System.out.println(" = " + recursiveTotal);

        System.out.println();
        System.out.println("Iterative:");
        int iterativeTotal = sumEvenIterative(n);
        System.out.println(" = " + iterativeTotal);
    }
}
```

![Output of Assignment 1](images/T1.png)

### 3.2 Assignment 2: Tiered Discount Using Recursion

The recursive function `finalPrice()` has the base case `stages == 0` (returns the price without any discount). In the recursion call, it first calculates the price after `stages - 1` discounts, then applies one more 10% discount (`* 0.9`) to it and prints the price for that stage. Because of this order, the stages are printed from 1 to N. For an initial price of `100000` and `3` stages, the prices are Rp90000.00, Rp81000.00, and Rp72900.00, so the final price is **Rp72900.00**. I used `Locale.US` in `printf` so the decimal separator is always a dot (`72900.00`), as in the example output.

File: `Assignment2.java`

```java
package week16;
import java.util.Locale;
import java.util.Scanner;

public class Assignment2 {
    // Each stage gives a 10% discount on the price after the previous stage
    static double finalPrice(double price, int stages) {
        if (stages == 0) {
            return (price);
        } else {
            double previousPrice = finalPrice(price, stages - 1);
            double discountedPrice = previousPrice * 0.9;
            System.out.printf(Locale.US, "Price after discount stage %d: Rp%.2f%n", stages, discountedPrice);
            return (discountedPrice);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the initial price: ");
        double initialPrice = sc.nextDouble();
        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        System.out.println();
        double result = finalPrice(initialPrice, stages);

        System.out.println();
        System.out.printf(Locale.US, "Final price: Rp%.2f%n", result);
    }
}
```

![Output of Assignment 2](images/T2.png)

---

## 4: CONCLUSION

From this jobsheet, I learned that a recursive function solves a problem by calling itself with a smaller input, and that it always needs two parts: a **base case** that stops the calls, and a **recursion call** that moves toward the base case. In Experiment 1, the trace of `factorialRecursive(5)` showed the expansion phase (the calls go deeper) and the substitution phase (the results are multiplied back), and changing `n - 1` to `n + 1` proved what happens without progress toward the base case: a `StackOverflowError`.

Comparing the recursive and iterative versions (factorial and power) showed that they produce the same results, but the iterative version uses a single call with a loop, while the recursive version creates one call for every step and keeps them on the call stack. Experiment 3 and Assignment 2 showed that recursion fits problems that repeat the same calculation on the previous result, such as yearly profit and tiered discounts, and that `double` calculations can print small rounding differences such as `136763.10000000003`.

In the assignments, I applied the same pattern to the sum of the first N even numbers and to the tiered discount, where the order of the statements around the recursion call decides whether the output is printed in ascending order. I think recursion makes the code shorter and closer to the mathematical definition, but I need to be careful with the base case and with the depth of the calls.
