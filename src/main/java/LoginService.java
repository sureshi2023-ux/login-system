package com.example;

public class LoginService {

    // Simple login method
    public boolean login(String username, String password) {

        // Hardcoded credentials (for simplicity)
        String validUsername = "admin";
        String validPassword = "1234";

        if (username == null || password == null) {
            return false;
        }

        return username.equals(validUsername) && password.equals(validPassword);
    }
}