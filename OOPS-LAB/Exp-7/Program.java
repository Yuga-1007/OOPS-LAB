package com.studyopedia;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Done {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.print("Enter dividend and divisor: ");
            int dividend = sc.nextInt();
            int divisor = sc.nextInt();
            
            if (divisor == 0) {
                System.out.println("Cannot divide by zero");
            } else {
                int quotient = dividend / divisor;
                System.out.println("Quotient = " + quotient);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input");
        } catch (ArithmeticException e) {
            System.out.println("Exception: / by zero");
        } finally {
            System.out.println("Program execution completed");
            sc.close();
        }
        
        System.out.println(" ");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name   : YUGASHREE R");
        System.out.println("Reg.No : 2117250020530");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~");
    }
}
