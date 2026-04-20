package com.mycompany.programrunner;

import java.util.Scanner;

public class ProgramRunner {
    
    public static String[] SignUp() {
        Scanner input = new Scanner(System.in);
        Login login = new Login();

        String firstname;
        String lastname; 
        String username; 
        String password;
        String phone;

        
        System.out.print("Enter First Name: ");
        firstname = input.nextLine();

        
        System.out.print("Enter Last Name: ");
        lastname = input.nextLine();

        
        while (true) {
            System.out.print("Enter Username: ");
            username = input.nextLine();
            if (login.checkUserName(username)) {
                System.out.println("Username successfully captured.");
                break;
            } else {
                System.out.println("Username is not correctly formatted. Must contain underscore and be no more than 5 characters.");
            }
        }

        
        while (true) {
            System.out.print("Enter Password: ");
            password = input.nextLine();
            if (login.checkPasswordComplexity(password)) {
                System.out.println("Password successfully captured.");
                break;
            } else {
                System.out.println("Password is not correctly formatted; must contain at least 8 characters, a capital letter, a number, and a special character.");
            }
        }

      
        while (true) {
            System.out.print("Enter Phone Number (starting with +27): ");
            phone = input.nextLine();
            if (login.checkCellPhoneNumber(phone)) {
                System.out.println("Cell phone number successfully added.");
                break;
            } else {
                System.out.println("Phone number incorrectly formatted or does not contain the South African code.");
            }
        }

        
        return new String[]{username, password};
    }

    
    public static void SignIn(String registeredUsername, String registeredPassword) {
        Scanner input = new Scanner(System.in);
        String usernameAttempt, passwordAttempt;

        System.out.println("\n--- LOGIN ---");

        while (true) {
            System.out.print("Enter Username: ");
            usernameAttempt = input.nextLine();
            System.out.print("Enter Password: ");
            passwordAttempt = input.nextLine();

            if (usernameAttempt.equals(registeredUsername) && passwordAttempt.equals(registeredPassword)) {
                System.out.println("Login successful! Welcome.");
                break;
            } else {
                System.out.println("Incorrect username or password. Please try again.");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("--- SIGN UP ---");
        String[] credentials = SignUp(); 
        SignIn(credentials[0], credentials[1]); 
    }
}