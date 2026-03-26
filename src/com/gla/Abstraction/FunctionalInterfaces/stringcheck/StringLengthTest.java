package com.gla.Interface.FunctionalInterfaces.stringcheck;

import java.util.function.Function;

public class StringLengthTest {
    public static void main(String[] args) {
        Function<String, Integer> stringLength = str -> str.length();

        String[] messages = {
                "Hello",
                "This message is too long",
                "Short msg"
        };

        int limit = 10;

        for (String msg : messages) {
            int length = stringLength.apply(msg);
            if (length > limit) {
                System.out.println("Message exceeds limit: " + msg);
            } else {
                System.out.println("Message within limit: " + msg);
            }
        }
    }
}