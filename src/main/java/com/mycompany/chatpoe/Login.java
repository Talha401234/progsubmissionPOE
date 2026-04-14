package com.mycompany.chatpoe;

public class Login {
    private String username;
    private String password;
    private String firstName;
    private String lastName;

    public Login(String username, String password,
                 String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public boolean loginUser(String enteredUsername,
                              String enteredPassword) {
        return this.username.equals(enteredUsername) &&
               this.password.equals(enteredPassword);
    }

    public String returnLoginStatus(String enteredUsername,
                                     String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName +
                   " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}