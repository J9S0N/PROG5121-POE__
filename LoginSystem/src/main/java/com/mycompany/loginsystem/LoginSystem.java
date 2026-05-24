/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginsystem;

/**
 *
 * @author USER
 */
import java.util.Scanner;

public class LoginSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();

        String firstName;
        String lastName;
        String username;
        String password;
        String phoneNumber;

        // Registration Inputs
        System.out.print("Enter your First Name: ");
        firstName = input.nextLine();

        System.out.print("Enter your Last Name: ");
        lastName = input.nextLine();

        System.out.print("Enter username (must not be more than 5 characters and must have a '_'): ");
        username = input.nextLine();

        System.out.print("Enter password (must have 8 characters or more, at least 1 number and a special character): ");
        password = input.nextLine();

        System.out.print("Enter cellphone number (must have a South African international code '+27'): ");
        phoneNumber = input.nextLine();
        
        //show userfeedback
        System.out.println(login.checkUserName(username));
        System.out.println(login.checkPasswordComplexity(password));
        System.out.println(login.checkCellPhoneNumber(phoneNumber));

        // Register Outcome
        boolean registered = login.registerUser(username, password, phoneNumber);

        if (registered) {
            System.out.println("Registration successful.");
        } else {
            System.out.println("Registration failed.");
        }
        
// LOGIN SECTION

boolean authenticated = false;

if (registered){

    System.out.println("\n--- Login ---");

    System.out.print("Enter username: ");
    String loginUser = input.nextLine();

    System.out.print("Enter password: ");
    String loginPass = input.nextLine();

    // LOGIN FLAG
    authenticated = login.loginUser(loginUser, loginPass);

    System.out.println(login.returnLoginStatus(firstName, lastName, authenticated));
}

// QUICKCHAT ACCESS CONTROL

if (authenticated) {

    System.out.println("Welcome to QuickChat");

    int option;

    do {

        System.out.println("""
                1) Send Messages
                2) Show recently sent messages
                3) Quit""");
        
        System.out.print("Select option: ");

        option = input.nextInt();
        input.nextLine();

        switch (option) {

            case 1:

                System.out.print("How many messages? ");

                int number = input.nextInt();
                input.nextLine();

                for (int i = 1; i <= number; i++) {

                   System.out.println("\nMessage " + i);

                   System.out.print("Recipient (must have a South African international code '+27'): ");
                   String recipient = input.nextLine();

                   System.out.print("Message (Must have less than 250 characters): ");
                   String text = input.nextLine();

                   Message message = new Message(recipient, text);

                   System.out.println("Choose an option:");
                   System.out.println("1) Send Message");
                   System.out.println("0) Disregard Message");
                   System.out.println("2) Store Message to send later");
                   System.out.print("Option: ");
                   
                   int choice = input.nextInt();
                   input.nextLine();

                   System.out.println(message.SentMessage(choice));
                }

                break;

            case 2:

                System.out.println("Coming Soon.");

                break;

            case 3:

                System.out.println("Goodbye.");

                break;

            default:

                System.out.println("Invalid option.");
        }

    } while (option != 3);

} else {

    System.out.println("Access to QuickChat denied.");
}        input.close();
    }
}
