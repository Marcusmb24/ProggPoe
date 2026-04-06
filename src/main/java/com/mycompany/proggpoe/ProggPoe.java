
package com.mycompany.proggpoe;

import java.util.Scanner;

public class ProggPoe {

    // 1. Username Logic
    static boolean checkUserinfo(String userInfo) {
        boolean hasUnderscore = userInfo.contains("_");

        if (userInfo.length() <= 5 && hasUnderscore) {
            System.out.println("Username successfully captured");
            return true;
        }

        System.out.println("Username is incorrectly formatted");
        return false;
    }

    // 2. Password Validation
    static boolean isValidPassword(String password) {
        String regex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[a-zA-Z\\d]).{8,}$";
        return password.matches(regex);
    }

    // 3. MAIN METHOD (needed to run)
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = input.nextLine();
        checkUserinfo(username);

        System.out.print("Enter password: ");
        String password = input.nextLine();
        boolean valid = isValidPassword(password);

        if (valid) {
            System.out.println("Password is valid");
        } else {
            System.out.println("Password is invalid");
        }

        input.close();
    }
}