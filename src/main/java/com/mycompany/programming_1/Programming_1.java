package com.mycompany.programming_1;

import java.util.Scanner;

public class Programming_1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- REGISTRATION ---
        System.out.println("--- REGISTER ---");

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter Username (must contain '_' and be max 5 characters): ");
        String username = scanner.nextLine();

        System.out.print("Enter Password (min 8 chars, 1 uppercase, 1 number, 1 special char): ");
        String password = scanner.nextLine();

        System.out.print("Enter Cell Phone Number (with international code, e.g. +27838968976): ");
        String cellPhoneNumber = scanner.nextLine();

        // Create Login object and attempt registration
        Login user = new Login(firstName, lastName, username , password, cellPhoneNumber);

        // Validate each field individually and display messages
        if (user.checkUserName()) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted; please ensure that your username "
                    + "contains an underscore and is no more than five characters in length.");
        }

        if (user.checkPasswordComplexity()) {
            System.out.println("Password successfully captured.");
        } else {
            System.out.println("Password is not correctly formatted; please ensure that the password "
                    + "contains at least eight characters, a capital letter, a number, and a special character.");
        }

        if (user.checkCellPhoneNumber()) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }

        // Full registration result
        String registrationResult = user.registerUser();
        System.out.println("\nRegistration Status: " + registrationResult);

        // Only proceed to login if registration was successful
        if (!registrationResult.startsWith("Registration successful")) {
            System.out.println("\nPlease fix the above errors and try again.");
            scanner.close();
            return;
        }

        System.out.println("\n--- LOGIN ---");

        System.out.print("Enter Username: ");
        String loginUsername = scanner.nextLine();

        System.out.print("Enter Password: ");
        String loginPassword = scanner.nextLine();

        
        scanner.close();
    }
}
