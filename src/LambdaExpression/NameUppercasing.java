package LambdaExpression;

import java.util.*;
import java.util.stream.*;

public class NameUppercasing {

    public static void main(String[] args) {

        List<String> employees = Arrays.asList(
                "Aman", "Riya", "Karan", "Neha", "Vikas"
        );

        System.out.println("Original Names:");
        employees.forEach(System.out::println);

        List<String> upperNames = employees.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("\nUppercase Names:");
        upperNames.forEach(System.out::println);
    }
}