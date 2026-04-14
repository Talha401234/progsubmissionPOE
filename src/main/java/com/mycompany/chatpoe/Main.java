package com.mycompany.chatpoe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Registration reg = new Registration();

        System.out.println("=== Register ===");

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter cell phone number (e.g. +27831234567): ");
        String cellNumber = scanner.nextLine();

        System.out.println(reg.registerUser(username, password, cellNumber));

        System.out.println("\n=== Login ===");
        Login login = new Login(username, password, firstName, lastName);

        System.out.print("Enter username: ");
        String loginUser = scanner.nextLine();

        System.out.print("Enter password: ");
        String loginPass = scanner.nextLine();

        System.out.println(login.returnLoginStatus(loginUser, loginPass));

        scanner.close();
    }
}