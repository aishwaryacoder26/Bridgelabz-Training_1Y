package com.gla.Interface.StaticMethods.security;

public class PasswordTest {
    public static void main(String[] args) {
        String[] passwords = {"password", "Pass1234", "abcDEF12", "Short1"};

        for (String pwd : passwords) {
            if (SecurityUtils.isStrongPassword(pwd)) {
                System.out.println(pwd + " is strong.");
            } else {
                System.out.println(pwd + " is weak.");
            }
        }
    }
}