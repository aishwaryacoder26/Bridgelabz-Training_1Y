package LambdaExpression;

import java.util.*;

public class PatientIDPrinting {

    public static void main(String[] args) {

        List<String> patientIDs = Arrays.asList(
                "P101", "P102", "P103", "P104", "P105"
        );

        System.out.println("Patient IDs:");
        patientIDs.forEach(System.out::println);
    }
}