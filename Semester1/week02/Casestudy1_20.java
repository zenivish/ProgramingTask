package week02;

import java.util.Scanner;
public class Casestudy1_20 {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int salary, child, allowance;
    double netSalary, penFund = 0.05;

    //input salary and number of children
    System.out.print("input your salary");
    salary = sc.nextInt();
    System.out.print("input your number of children");
    child = sc.nextInt();

    //calculate
    allowance = child * 150000;
    netSalary = salary - (salary * penFund) + allowance;

    //output
    System.out.println("allowance" + allowance);
    System.out.println("net salary" + netSalary);
    
    sc.close();

    }
} 