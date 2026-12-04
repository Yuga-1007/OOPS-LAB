package com.studyopedia;

import java.util.Scanner;

public class Done {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        System.out.println("Bank Transaction Menu");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit and Withdraw");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter deposit amount: ");
                double deposit = sc.nextDouble();
                if (deposit <= 0) {
                    System.out.println("Invalid deposit amount");
                } else {
                    balance += deposit;
                    System.out.printf("Final Balance = %.2f%n", balance);
                }
                break;

            case 2:
                System.out.print("Enter withdrawal amount: ");
                double withdraw = sc.nextDouble();
                if (withdraw <= 0) {
                    System.out.println("Invalid withdrawal amount");
                } else if (withdraw > balance) {
                    System.out.println("Insufficient balance");
                } else {
                    balance -= withdraw;
                    System.out.printf("Final Balance = %.2f%n", balance);
                }
                break;

            case 3:
                System.out.print("Enter deposit amount: ");
                double dep = sc.nextDouble();
                System.out.print("Enter withdrawal amount: ");
                double with = sc.nextDouble();
                if (dep <= 0) {
                    System.out.println("Invalid deposit amount");
                } else if (with <= 0) {
                    System.out.println("Invalid withdrawal amount");
                } else if (with > (balance + dep)) {
                    System.out.println("Insufficient balance");
                } else {
                    balance = balance + dep - with;
                    System.out.printf("Final Balance = %.2f%n", balance);
                }
                break;

            default:
                System.out.println("Invalid menu choice");
        }

        System.out.println();
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name   : YUGASHREE R");
        System.out.println("Reg.No : 2117250020530");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");

        sc.close();
    }
}
