# JOBSHEET 12 - FUNCTIONS 1

**Student Identity:**
* **Name:** Mohammad Wisnu
* **NIM:** 264107020193
* **Class / Attendance No.:** TI 1I / 20

---

## 1: PRACTICAL OBJECTIVES

The objectives of this practical work are:

1. Students are able to understand how to use *static* functions in Java with parameters and return values.
2. Students are able to write programs using *static* functions and execute those functions.
3. Students are able to use *varargs* parameters and compare programs written with and without functions.

---

## 2: EXPERIMENT RESULTS & ANALYSIS

### 2.1 Experiment 1: Creating a Function Without Parameters

This experiment creates the `menu()` function, which has no parameters and returns nothing, and calls it from `main`. All code in this report uses the `week14` package and the attendance suffix `20`. The function written as `Menu()` in the jobsheet is named `menu()` in the code.

#### 2.1.1 Java Program Code
```java
package week14;

public class Ex1Cafe20 {
    public static void menu() {
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }
    public static void main(String[] args) {
        menu();
        
    }
}
```

#### 2.1.2 Running Result / Screenshot
![Output Experiment 1](images/P1.png)

#### 2.1.3 Answers to Questions

* **Question 1:** Does a function without parameters always have to be of type `void`? Give one example that returns a value.
  * **Answer:** **No.** The return type and the parameter list are independent. A function with no parameters can return any type. `void` is only used when the function does something (such as printing) and gives nothing back. For example, a parameterless function that returns a value in the cafe program:
    ```java
    public static int menuCount() {
        return 6;
    }
    ```
    It is called with `int total = menuCount();`, and `total` holds **6**.

* **Question 2:** Call `Menu()` three times and compare with writing the statements directly in `main`.
  * **Answer:** Calling `menu()` three times prints the menu **3 times** (verified by running the program). With a function, the code needs **14 lines**: 11 lines for the function (signature, 9 `println` statements, closing brace) plus 3 call lines. Without a function, `main` needs **27 lines** (3 × 9 `println`). The benefits of functions are: (1) the code is written once and reused, (2) the program is shorter and easier to read, (3) a change such as a new price is made in one place instead of three, and (4) each function can be tested on its own.

  ![Output Experiment 1 Question 2](images/P1_Q2.png)

* **Question 3:** Remove `static` from `menu()` and compile. What error appears?
  * **Answer:** The compiler reports:
    ```
    error: non-static method menu() cannot be referenced from a static context
    ```
    `main` is `static`, so it belongs to the class and runs without any object. A non-static method belongs to an object, so it can only be called through an object (for example `new Ex1Cafe20().menu()`). Calling it directly from `main` is not allowed, which is why `static` is needed here.

  ![Output Experiment 1 Question 3](images/P1_Q3.png)

* **Question 4:** Move `menu()` below `main`. Does the result change? Describe the execution flow.
  * **Answer:** **The result does not change.** The menu is displayed exactly as before. The execution flow is: (1) the JVM loads the class and looks for `public static void main(String[] args)` as the entry point, (2) the statements in `main` run from top to bottom, (3) the call `menu()` makes the program jump to the `menu()` function, (4) the 9 `println` statements run in order and the menu appears on the screen, (5) the program returns to `main`, which has no more statements, so the program ends. The order of declarations does not matter because the compiler reads the whole class before running anything, so it already knows every function. The execution order is decided by where functions are *called*, not by where they are *written*.

  ![Output Experiment 1 Question 4](images/P1_Q4.png)

---

### 2.2 Experiment 2: Creating a Function With Parameters

This experiment adds parameters to `menu()` so the output depends on the values passed from `main`. The file already includes the Question 4 modification: the extra `visitHour` parameter and input via `Scanner`.

#### 2.2.1 Java Program Code
```java
package week14;
import java.util.Scanner;
public class Ex2Cafe20 {
    public static void menu(String customorName, boolean isMember, int visitHour) {
        System.out.println("Welcome " + customorName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy off 10% off every purchase!");
        }
        if ( visitHour >= 14 && visitHour <= 16 ) {
            System.out.println("Happy Hour! 20% discount on all drinks");            
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        System.out.print("Are you a member (y/n)? ");
        String memberInput = sc.nextLine().trim().toLowerCase();
        boolean isMember = memberInput.equals("y");

        System.out.print("Enter visit hour (0-23): ");
        int visitHour = sc.nextInt();

        System.out.println();
        menu(customerName, isMember, visitHour);

        sc.close();
    }
}
```

#### 2.2.2 Running Result / Screenshot
Customer "Andi", member, visiting at 10:00 (equivalent to `Menu("Andi", true)`):

![Output Experiment 2 Andi](images/P2_A.png)

Customer "Budi", not a member, visiting at 10:00 (equivalent to `Menu("Budi", false)`):

![Output Experiment 2 Budi](images/P2_B.png)

#### 2.2.3 Answers to Questions

* **Question 1:** What is the purpose of parameters? Compare `Menu("Andi", true)` and `Menu("Budi", false)`.
  * **Answer:** Parameters let the same function work with different data, so it does not need to be rewritten for each customer. `customerName` controls the greeting: it prints **"Welcome Andi!"** for the first call and **"Welcome Budi!"** for the second. `isMember` controls the `if` block: with `true` the line *"You are a member, enjoy off 10% off every purchase!"* appears, with `false` that line is **skipped**. The menu list below is the same in both outputs.

* **Question 2:** Difference between a parameter and an argument.
  * **Answer:** A **parameter** is the variable declared in the function header: `customerName` and `isMember` in `menu(String customerName, boolean isMember)`. An **argument** is the actual value given at the call: `"Andi"` and `true` in `menu("Andi", true)`. The parameters are defined once, while the arguments can be different at every call.

* **Question 3:** Try `Menu()` and `Menu(true, "Andi")`. What rules must arguments follow?
  * **Answer:** Both calls were tested against the final three-parameter version in `Ex2Cafe20` (`String, boolean, int`). The jobsheet's two-parameter version gives the same kind of message with `required: String,boolean`.

    Call `menu()`:
    ```
    error: method menu in class Ex2Cafe20 cannot be applied to given types;
      required: String,boolean,int
      found:    no arguments
      reason: actual and formal argument lists differ in length
    ```
    Call `menu(true, "Andi")`:
    ```
    error: method menu in class Ex2Cafe20 cannot be applied to given types;
      required: String,boolean,int
      found:    boolean,String
      reason: actual and formal argument lists differ in length
    ```
    Calling with the right number of arguments but the wrong order, `menu(isMember, customerName, visitHour)`, gives `reason: argument mismatch; boolean cannot be converted to String`. The rules are: (1) the **number** of arguments must equal the number of parameters, (2) the **type** of each argument must match its parameter, and (3) the **order** of arguments must follow the order of the parameters.

  ![Output Experiment 2 Question 3, call menu()](images/P2_Q3a.png)
  ![Output Experiment 2 Question 3, call menu(true, "Andi")](images/P2_Q3b.png)

* **Question 4:** Add `visitHour`, read input with `Scanner`, and test "Budi" (member) at 15:00.
  * **Answer:** The modification is already in the code above. `menu()` has the parameter `int visitHour` and prints "Happy Hour! 20% discount on all drinks" when `visitHour >= 14 && visitHour <= 16`. `main` reads the name, member status (`y`/`n`), and visit hour with `Scanner`, then passes them as arguments. For Budi (member) at 15:00 the output shows both the member message and the Happy Hour message.

  ![Output Experiment 2 Question 4c](images/P2_Q4c.png)

* **Question 5:** Output of the `changeName()` snippet.
  * **Answer:** The output is:
    ```
    Inside the function: Guest
    In main: Andi
    ```
    Java passes arguments **by value**. The parameter `name` in `changeName()` is a separate local variable that only receives a copy of the value from `main`. Assigning `"Guest"` to it changes only that local variable, so the `name` in `main` stays `"Andi"`. Therefore a parameter is **not the same variable** as the one in `main`, even though both are called `name`. They live in different scopes.

  ![Output Experiment 2 Question 5](images/P2_Q5.png)

---

### 2.3 Experiment 3: Creating a Function with a Return Value

This experiment creates `calculateTotalPrice20(int menuChoice, int itemCount)` that returns the total price. The file also contains the Question 4 solution, `calculateDiscount(...)`, which is called from `main`.

#### 2.3.1 Java Program Code
```java
package week14;
import java.util.Scanner;
public class Ex3Cafe20 {
    
    public static void menu(String customorName, boolean isMember, int visitHour) {
        System.out.println("Welcome " + customorName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy off 10% off every purchase!");
        }
        if ( visitHour >= 14 && visitHour <= 16 ) {
            System.out.println("Happy Hour! 20% discount on all drinks");            
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPrice20(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 2000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int discountPercent = 0;

        if (promoCode.equals("DISCOUNT50")) {
            discountPercent += 50;
        } else if (promoCode.equals("DISCOUNT30")) {
            discountPercent += 30;   
        } else {
            System.out.println("Invalid");
        }

        if (isMember) {
            discountPercent += 10;
        }

        int discountAmount = (total * discountPercent) / 100;
        return discountAmount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        System.out.print("Are you a member (y/n)? ");
        String memberInput = sc.nextLine().trim().toLowerCase();
        boolean isMember = memberInput.equals("y");

        System.out.print("Enter visit hour (0-23): ");
        int visitHour = sc.nextInt();

        System.out.println();
        menu(customerName, isMember, visitHour);

        System.out.print("\nEnter the menu number you want to order: ");
        int menuChoice = sc.nextInt();

        System.out.print("Enter the number of items you want to order: ");
        int itemCount = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter promo code: ");
        String promoCode = sc.nextLine();

        int totalPayment = calculateTotalPrice20 (menuChoice, itemCount);
        int discount = calculateDiscount (totalPayment, promoCode, isMember);
        int finalTotal = totalPayment - discount;

        System.out.println("\nTotal price: Rp" + totalPayment);
        System.out.println("Discount amount: Rp" + discount);
        System.out.println("Total to be paid: Rp" + finalTotal);

        sc.close();
    }
}
```

#### 2.3.2 Running Result / Screenshot
Customer "Budi" (member) at 15:00 orders 2 Lattes with promo code `DISCOUNT50`:

![Output Experiment 3](images/P3.png)

The total price is 2 × 22,000 = Rp44,000. The discount is 50% (promo) + 10% (member) = 60%, so Rp44,000 × 60 / 100 = Rp26,400, and the total to be paid is Rp17,600.

#### 2.3.3 Answers to Questions

* **Question 1:** Return type and parameters of `calculateTotalPrice20`.
  * **Answer:** The return type is **`int`**. The first parameter, `menuChoice`, is the menu number chosen by the customer (1 to 6), used as `menuChoice - 1` to pick the price from the `itemPrices` array. The second parameter, `itemCount`, is the number of portions ordered. Unlike `menu()`, which is `void` and only prints, this function **returns** the total price. A function needs a return value when the caller must use the result for further work (store it, add a discount, display it later), as with `totalPayment`. A function does not need one when it only performs an action such as printing the menu.

* **Question 2:** Compare calling the function without storing the result and deleting `return totalPrice;`.
  * **Answer:**
    * (a) Calling `calculateTotalPrice20(menuChoice, itemCount);` without a variable **does not cause an error**. The program compiles and runs, but the returned value is thrown away. In my test, `totalPayment` stayed `0`, so the output showed `Total price: Rp0`.
    * (b) Deleting `return totalPrice;` **causes a compile error**:
      ```
      error: missing return statement
      ```
    * Conclusion: a function with a non-`void` return type **must** return a value on every path, but the caller is free to use or ignore that value.

  ![Output Experiment 3 Question 2b](images/P3_Q2b.png)

* **Question 3:** Enter menu number 7, then 0. What error appears?
  * **Answer:** Menu number 7 gives:
    ```
    Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    ```
    and menu number 0 gives:
    ```
    Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 6
    ```
    Both happen inside `calculateTotalPrice20`. The array `itemPrices` has 6 elements with valid indexes 0 to 5. Menu 7 becomes index `7 - 1 = 6` and menu 0 becomes index `0 - 1 = -1`, both outside the array. This is a **run-time** error, so the program compiles but crashes when the invalid number is entered.

  ![Output Experiment 3 Question 3, menu 7](images/P3_Q3a.png)
  ![Output Experiment 3 Question 3, menu 0](images/P3_Q3b.png)

* **Question 4:** Create `calculateDiscount(int total, String promoCode, boolean isMember)`.
  * **Answer:** The function is in the code above. It starts from `discountPercent = 0`, adds 50 for `DISCOUNT50` or 30 for `DISCOUNT30`, adds 10 more for members, and returns `(total * discountPercent) / 100`. The multiplication is done **before** the division. If it were written `total * (discountPercent / 100)`, then `30 / 100` would be `0` in `int` arithmetic and the discount would always be Rp0 (I confirmed this by running that variant). `main` displays the total price, the discount amount, and the total to be paid.

  Non-member with `DISCOUNT30` (Rp30,000 → discount Rp9,000 → pay Rp21,000):

  ![Output Experiment 3 Question 4, DISCOUNT30](images/P3_Q4a.png)

  Non-member with an unknown promo code, so no promo discount applies:

  ![Output Experiment 3 Question 4, invalid promo](images/P3_Q4b.png)

#### 2.3.4 Modification Code (Question 3a and 3b)
`Ex3Q3Cafe20.java` lets the user order several menu items and enter `0` to finish. Menu numbers outside 1 to 6 are rejected with "Menu not available", and the program shows the grand total.
```java
package week14;
import java.util.Scanner;
public class Ex3Q3Cafe20 {

    public static void menu() {
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPrice20(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grandTotal = 0;
        int menuChoice;

        menu();

        do {
            System.out.print("\nEnter the menu number you want to order (0 to finish): ");
            menuChoice = sc.nextInt();

            if (menuChoice == 0) {
                break;
            }

            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
            } else {
                System.out.print("Enter the number of items you want to order: ");
                int itemCount = sc.nextInt();

                int totalPayment = calculateTotalPrice20(menuChoice, itemCount);
                System.out.println("Subtotal: Rp" + totalPayment);
                grandTotal += totalPayment;
            }
        } while (true);

        System.out.println("\nGrand total of the order: Rp" + grandTotal);

        sc.close();
    }
}
```

#### 2.3.5 Modification Running Result / Screenshot
The order is 2 × Black Coffee (menu 1), 1 × Latte (menu 3), then menu 7 is rejected and `0` ends the order. The grand total is 30,000 + 22,000 = Rp52,000.

![Output Experiment 3 Modification](images/P3M.png)

---

### 2.4 Experiment 4: Varargs Functions

This experiment uses a varargs parameter so one function accepts any number of arguments. The file already contains the answers to Questions 2 to 4: the for-each loop, the call with an array, `listVisitorsByTable`, and `calculateTotalPurchase`.

#### 2.4.1 Java Program Code
```java
package week14;
public class CafeVisitors20 {

    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    static void listVisitorsByTable(int tableNumber, String... visitorNames) {
        System.out.println("Table " + tableNumber + " - Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    static int calculateTotalPurchase(int... prices) {
        int total = 0;
        for (int price : prices) {
            total += price;
        }
        return total;
    }

    public static void main(String[] args) {
        listVisitors("Ali", "Budi", "Citra");
        listVisitors("Andi");
        listVisitors("Doni", "Eti", "Fahmi", "Galih");
        listVisitors();

        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(guests);

        listVisitorsByTable(4, "Budi", "Citra");

        System.out.println("Total (1 item): Rp" + calculateTotalPurchase(15000));
        System.out.println("Total (3 items): Rp" + calculateTotalPurchase(15000, 20000, 12000));
        System.out.println("Total (5 items): Rp" + calculateTotalPurchase(15000, 20000, 22000, 10000, 18000));
    }
}
```

#### 2.4.2 Running Result / Screenshot
![Output Experiment 4](images/P4.png)

#### 2.4.3 Answers to Questions

* **Question 1:** Meaning of `String... visitorNames` and the call `listVisitors()`.
  * **Answer:** The three dots mean **varargs** (variable-length arguments): the function accepts **zero or more** `String` arguments. Calling `listVisitors()` with no arguments **still runs** with no compile-time or run-time error. The output is only `Visitor Name List:` and no names, because the array is empty (length 0).

* **Question 2:** Prove that `visitorNames` is an array.
  * **Answer:** (a) The function uses a for-each loop, `for (String name : visitorNames)`, which works on arrays. (b) The call `listVisitors(guests)` with `String[] guests = {"Ali", "Budi", "Citra"}` works and prints the three names. So inside the function a varargs parameter **is an array**, and a caller may pass either separate values or a ready-made array.

* **Question 3:** `listVisitorsByTable(int tableNumber, String... visitorNames)` and two wrong declarations.
  * **Answer:** The correct form prints `Table 4 - Visitor Name List:` followed by the names. Both wrong forms fail with the same message:
    ```
    error: varargs parameter must be the last parameter
        static void listVisitors(String... visitorNames, int tableNumber) {
    ```
    ```
    error: varargs parameter must be the last parameter
        static void listVisitors(String... visitorNames, int... tableNumber) {
    ```
    Two rules: (1) a varargs parameter must be the **last** parameter of the function, and (2) a function can have **only one** varargs parameter.

  ![Output Experiment 4 Question 3a](images/P4_Q3a.png)
  ![Output Experiment 4 Question 3b](images/P4_Q3b.png)

* **Question 4:** `calculateTotalPurchase(int... prices)`.
  * **Answer:** The function adds all prices in a loop and returns the sum. With 1 argument (15000) the result is **Rp15000**, with 3 arguments (15000, 20000, 12000) it is **Rp47000**, and with 5 arguments (15000, 20000, 22000, 10000, 18000) it is **Rp85000**, as shown in the last three lines of the output above.

---

### 2.5 Experiment 5: Writing Programs with Functions versus Without Functions

This experiment compares the same cuboid program written without functions and with functions.

#### 2.5.1 Java Program Code
Version without functions (`CuboidCalculator20.java`):
```java
package week14;
import java.util.Scanner;
public class CuboidCalculator20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int length, width, height, area, volume;

        System.out.print("Enter the length: ");
        length = input.nextInt();

        System.out.print("Enter the width: ");
        width = input.nextInt();

        System.out.print("Enter the height: ");
        height = input.nextInt();

        area = length * width;
        System.out.println("The area of the rectangle is " + area);
        volume = length * width * height;
        System.out.println("The volume of the cuboid is " + volume);

        input.close();
    }
    
}
```
Version with functions (`CuboidCalculatorFunction20.java`):
```java
package week14;
import java.util.Scanner;
public class CuboidCalculatorFunction20 {

    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }

    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int length, width, height, area, volume;

        System.out.print("Enter the length: ");
        length = input.nextInt();

        System.out.print("Enter the width: ");
        width = input.nextInt();

        System.out.print("Enter the height: ");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The area of the rectangle is " + area);

        volume = calculateVolume(height, length, width);
        System.out.println("The volume of the cuboid is " + volume);

        input.close();
    }
}
```

#### 2.5.2 Running Result / Screenshot
Input length = 4, width = 3, height = 5. Version without functions:

![Output Experiment 5 without functions](images/P5_A.png)

Version with functions:

![Output Experiment 5 with functions](images/P5_B.png)

#### 2.5.3 Answers to Questions

* **Question 1:** Is the output the same? Describe the execution order.
  * **Answer:** **Yes**, both versions print an area of **12** and a volume of **60**. In the version with functions the order is: (1) the program starts in `main`, (2) it reads length = 4, width = 3, and height = 5, (3) `calculateArea(4, 3)` is called, returns 12, and `area` is printed, (4) `calculateVolume(5, 4, 3)` is called, (5) inside it, `calculateArea(4, 3)` is called again and returns 12, (6) `calculateVolume` multiplies 12 × 5 = 60 and returns it to `main`, and (7) `volume` is printed. `calculateArea` is therefore called **twice** in total, once from `main` and once from `calculateVolume`.

* **Question 2:** Output of `FunctionTrace`.
  * **Answer:** The output is:
    ```
    8 6 4 2 
    3 1 
    ```
    Line 18: `multiplyByTwo(3)` returns 6, so `a = 6`. Line 19: the argument `multiplyByTwo(1)` is evaluated first and gives 2, then `add(6, 2)` returns 8, so `b = 8`. Line 20: `display(8)` counts down by 2 and prints `8 6 4 2`. Line 21: the innermost call `add(b, -a)` is `add(8, -6) = 2`, then `+ 1` gives 3, and `display(3)` prints `3 1`. Calls inside an argument are always evaluated first, and their results are passed to the outer call.

  ```java
package week14;
public class FunctionTrace20 {
    static int multiplyByTwo(int x) {
        return x * 2;
    }

    static int add(int a, int b) {
        return a + b;
    }

    static void display(int n) {
        for (int i = n; i > 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int a = multiplyByTwo(3);
        int b = add(a, multiplyByTwo(1));
        display(b);
        display(add(b, -a) + 1);
    }
}
  ```
  ![Output Experiment 5 Question 2](images/P5_Q2.png)

* **Question 3:** Change the call to `calculateVolume(length, width, height)`.
  * **Answer:** For the input 4, 3, 5 the result is **not different** (still 60). With the swapped call, `height = 4`, `a = 3`, `b = 5`, so the function computes `calculateArea(3, 5) * 4 = 15 * 4 = 60`. The volume is a product of the same three numbers, and multiplication does not depend on order. A function whose result becomes wrong when the order is swapped is `calculateChange(int paid, int price)` which returns `paid - price`: `calculateChange(50000, 35000)` gives **15000**, but `calculateChange(35000, 50000)` gives **-15000** (verified by running). The compiler **cannot** detect this mistake, because both arguments are `int`, so the swapped call is still valid. By contrast, `menu(true, "Andi")` in Experiment 2 is caught at compile time because `boolean` and `String` do not match the parameter types `String` and `boolean`. Clear parameter names and careful calls are the only protection when the types are the same.

* **Question 4:** Add `calculateCuboidSurfaceArea` and compare with the version without functions.
  * **Answer:** `CuboidSurface20.java` adds the function, which uses `calculateArea` for each of the three pairs of faces: `2 * (area(l, w) + area(l, h) + area(w, h))`. Three cuboids were tested:

    | Cuboid (l × w × h) | Surface area | Volume |
    | :---: | :---: | :---: |
    | 4 × 3 × 5 | 94 | 60 |
    | 2 × 2 × 2 | 24 | 8 |
    | 10 × 6 × 3 | 216 | 180 |

    The version **with functions** is more concise for repeated calculations and easier to fix. Each formula is written in one place and called for every cuboid. If a formula is wrong, one edit fixes every result. In the version without functions, the same formulas would be copied for each cuboid, so the code grows with every cuboid and a wrong formula must be corrected in every copy, with a risk of missing one. For a single small calculation the version without functions can be shorter, but it does not scale.

#### 2.5.4 Modification Code (Question 4)
```java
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
```

#### 2.5.5 Modification Running Result / Screenshot
![Output Experiment 5 Question 4](images/P5_Q4.png)

---

## 3: ASSIGNMENTS

### 3.1 Assignment 1: Cube and Pyramid Program (even attendance number 20)

My attendance number is 20 (even), so I created the class `CubePyramid20` with `squareArea`, `cubeVolume`, `cubeSurfaceArea` (which calls `squareArea`), and `squarePyramidVolume` (which calls `squareArea` and returns a `double`). The division uses `3.0` so the result is not truncated. `main` shows a menu repeatedly and stops when the user chooses `0`.

```java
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
```

![Output Assignment 1](images/T1.png)

The test uses a square of side 5 (area 25), a cube of side 3 (volume 27, surface area 54), an invalid option (9), and square pyramids with base 4 and height 9 (volume 48.0) and base 3 and height 7 (volume 21.0).

### 3.2 Assignment 2: Waste Bank

The class `WasteBank20` contains `inputDeposits` (returns `double[]`), `displayDeposits`, `totalDeposits` (returns `double`), `calculateBalance` (returns `double`), and `topDepositor` (returns the `int` index). The price is Rp3,000 per kg. `main` reads N and calls all functions.

```java
package week14;
import java.util.Scanner;
public class WasteBank20 {

    static Scanner sc = new Scanner(System.in);
    static final double PRICE_PER_KG = 3000;

    static double[] inputDeposits(int n) {
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the deposit weight of customer " + (i + 1) + " (kg): ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }

    static void displayDeposits(double[] deposits) {
        System.out.println("Deposit Data:");
        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }

    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double weight : deposits) {
            total += weight;
        }
        return total;
    }

    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }

    static int topDepositor(double[] deposits) {
        int topIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[topIndex]) {
                topIndex = i;
            }
        }
        return topIndex;
    }

    public static void main(String[] args) {
        System.out.print("Enter the number of customers: ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(n);

        System.out.println();
        displayDeposits(deposits);

        System.out.println("\nBalance of each customer (Rp3,000 per kg):");
        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], PRICE_PER_KG);
            System.out.println("Customer " + (i + 1) + ": Rp" + balance);
        }

        System.out.println("\nTotal deposit weight: " + totalDeposits(deposits) + " kg");

        int top = topDepositor(deposits);
        System.out.println("Top depositor: Customer " + (top + 1) + " with " + deposits[top] + " kg");

        sc.close();
    }
}
```

![Output Assignment 2](images/T2.png)

With deposits of 12.5, 8, 20.25, and 5 kg, the total is 45.75 kg and customer 3 (20.25 kg) is the top depositor with a balance of Rp60,750.

### 3.3 Assignment 3: Laundry Summary

#### 3.3.1 Part (a): Fixed data (4 services, 6 days)
The class `LaundrySummary20` stores the weights in a 2-dimensional array and the service names, prices, and day names in 1-dimensional arrays. It has functions for input, table display, `totalPerService`, the top service, `busiestDay`, and income.

```java
package week14;
import java.util.Scanner;
public class LaundrySummary20 {

    static void inputData(int[][] data, String[] services, String[] days) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print("Enter the weight (kg) of " + services[i] + " on " + days[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.printf("%-14s%-10s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%6s", day);
        }
        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-14s%-10d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%6d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayTopService(int[][] data, String[] services) {
        int topIndex = 0;
        for (int i = 1; i < services.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, topIndex)) {
                topIndex = i;
            }
        }
        System.out.println("Service with the highest total laundry weight: "
                + services[topIndex] + " (" + totalPerService(data, topIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int busiestIndex = 0;
        int maxTotal = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (dayTotal > maxTotal) {
                maxTotal = dayTotal;
                busiestIndex = j;
            }
        }
        return busiestIndex;
    }

    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            System.out.println(services[i] + ": Rp" + income);
            totalIncome += income;
        }
        System.out.println("Total income: Rp" + totalIncome);
    }

    public static void main(String[] args) {
        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int[][] data = new int[services.length][days.length];

        inputData(data, services, days);

        System.out.println("\n===== LAUNDRY SUMMARY =====");
        displayTable(data, services, prices, days);

        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.println("Total " + services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(data, services);

        int busiest = busiestDay(data);
        System.out.println("Busiest day: " + days[busiest]);

        System.out.println("\nIncome per service:");
        displayIncome(data, services, prices);
    }
}
```

![Output Assignment 3a](images/T3a.png)

Using the data in the jobsheet, the totals are Wash & Dry 100 kg, Wash & Iron 140 kg, Iron Only 48 kg, and Express 34 kg. The top service is **Wash & Iron (140 kg)** and the busiest day is **Sat** (82 kg in total). The income is Rp600,000 + Rp1,120,000 + Rp240,000 + Rp408,000, a total of **Rp2,368,000**.

#### 3.3.2 Part (b): Number of services and days from user input
`LaundrySummaryDynamic20` reads the number of services and days, then the name and price of each service. The days are labelled "Day 1", "Day 2", and so on. The arrays are created after the sizes are known, and every function uses `.length` instead of fixed numbers, so the calculation works for any size.

```java
package week14;
import java.util.Scanner;
public class LaundrySummaryDynamic20 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] services, String[] days) {
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print("Enter the weight (kg) of " + services[i] + " on " + days[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.printf("%-14s%-10s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%8s", day);
        }
        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-14s%-10d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayTopService(int[][] data, String[] services) {
        int topIndex = 0;
        for (int i = 1; i < services.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, topIndex)) {
                topIndex = i;
            }
        }
        System.out.println("Service with the highest total laundry weight: "
                + services[topIndex] + " (" + totalPerService(data, topIndex) + " kg)");
    }

    static int busiestDay(int[][] data) {
        int busiestIndex = 0;
        int maxTotal = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal += data[i][j];
            }
            if (dayTotal > maxTotal) {
                maxTotal = dayTotal;
                busiestIndex = j;
            }
        }
        return busiestIndex;
    }

    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            System.out.println(services[i] + ": Rp" + income);
            totalIncome += income;
        }
        System.out.println("Total income: Rp" + totalIncome);
    }

    public static void main(String[] args) {
        System.out.print("Enter the number of services: ");
        int serviceCount = sc.nextInt();
        System.out.print("Enter the number of days: ");
        int dayCount = sc.nextInt();
        sc.nextLine();

        String[] services = new String[serviceCount];
        int[] prices = new int[serviceCount];
        String[] days = new String[dayCount];

        for (int i = 0; i < serviceCount; i++) {
            System.out.print("Enter the name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine();
            System.out.print("Enter the price per kg of " + services[i] + ": ");
            prices[i] = sc.nextInt();
            sc.nextLine();
        }

        for (int j = 0; j < dayCount; j++) {
            days[j] = "Day " + (j + 1);
        }

        int[][] data = new int[serviceCount][dayCount];
        inputData(data, services, days);

        System.out.println("\n===== LAUNDRY SUMMARY =====");
        displayTable(data, services, prices, days);

        System.out.println();
        for (int i = 0; i < serviceCount; i++) {
            System.out.println("Total " + services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(data, services);

        int busiest = busiestDay(data);
        System.out.println("Busiest day: " + days[busiest]);

        System.out.println("\nIncome per service:");
        displayIncome(data, services, prices);
    }
}
```

![Output Assignment 3b](images/T3b.png)

The test uses 3 services and 4 days. The top service is Wash & Dry (100 kg), the busiest day is Day 4, and the total income is Rp1,045,000.

---

## 4: CONCLUSION

In this jobsheet I learned that a function lets me write a piece of logic once and use it many times. A function with parameters (`menu(String, boolean, int)`) changes its behaviour with the arguments it receives, and Java passes those arguments by value, so changing a parameter inside the function does not change the variable in `main`. A function with a return value (`calculateTotalPrice20`, `calculateDiscount`) gives its result back to the caller, and a non-`void` function must return on every path or the compiler reports `missing return statement`.

I also found that the compiler checks the number, type, and order of arguments, but it cannot catch a swapped order when the types are the same, as in `calculateChange(paid, price)`. Varargs (`String...`, `int...`) let one function accept any number of arguments and treat them as an array, but the varargs parameter must be last and there can be only one. Experiment 5 and the assignments showed that functions calling other functions (`calculateVolume` calls `calculateArea`, `cubeSurfaceArea` calls `squareArea`) make the code shorter and easier to fix than copying formulas.

Finally, arrays combined with functions, as in `WasteBank20` and the laundry programs, make it easy to process many records. Careful input checking is still needed, as shown by the `ArrayIndexOutOfBoundsException` when menu number 7 or 0 was used in Experiment 3.
