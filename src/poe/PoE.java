/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poe;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class PoE

public class AccountApplication {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        String username;
        String password;
        String phone;

        // User input
        System.out.print("Enter username: ");
        username = input.nextLine();

        System.out.print("Enter password: ");
        password = input.nextLine();

        System.out.print("Enter South African phone number: ");
        phone = input.nextLine();

        // Check username
        if (username.length() < 5) {
            System.out.println("Username must be at least 5 characters.");
        }
        // Check password
        else if (password.length() < 8) {
            System.out.println("Password must be at least 8 characters.");
        }
        // Check phone number
        else if (phone.length() != 10 || phone.charAt(0) != '0') {
            System.out.println("Invalid phone number. Must be 10 digits and start with 0.");
        }
        // If all correct
        else {
            System.out.println("Account created successfully!");
            System.out.println("Username: " + username);
            System.out.println("Phone: " + phone);
        }

        input.close();
    }
}
