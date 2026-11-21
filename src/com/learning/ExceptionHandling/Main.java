package com.learning.ExceptionHandling;

public class Main {


    // MAIN METHOD - FIRST
    public static void main(String[] args) {

        // 1. Custom Exception
        System.out.println("----- CUSTOM EXCEPTION -----");

        try {
            withdraw(5000, 7000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        // 2. Multiple Catch Blocks
        System.out.println("\n----- MULTIPLE CATCH -----");

        try {
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format!");
        } catch (Exception e) {
            System.out.println("Something went wrong!");
        }

        // 3. Unchecked Exception
        System.out.println("\n----- UNCHECKED EXCEPTION -----");

        try {
            int number = Integer.parseInt("ABC");
            System.out.println(number);
        } catch (NumberFormatException e) {
            System.out.println("Cannot convert String into Integer!");
        }

        // 4. Finally Block
        System.out.println("\n----- FINALLY BLOCK -----");

        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        } finally {
            System.out.println("Finally block executed!");
        }

        // 5. Exception Propagation
        System.out.println("\n----- EXCEPTION PROPAGATION -----");

        try {
            methodA();
        } catch (ArithmeticException e) {
            System.out.println("Exception handled in main!");
            System.out.println(e.getMessage());
        }

        System.out.println("\nProgram completed successfully!");
    }


    // CUSTOM EXCEPTION + THROW + THROWS
    static void withdraw(double balance, double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Invalid withdrawal amount!");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance!");
        }

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: "
                + (balance - amount));
    }


    // EXCEPTION PROPAGATION
    static void methodA() {
        methodB();
    }

    static void methodB() {
        methodC();
    }

    static void methodC() {
        int result = 10 / 0;
    }
}


// CUSTOM EXCEPTION CLASS
class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}



