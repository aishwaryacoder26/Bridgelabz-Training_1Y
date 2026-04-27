package StreamAPI;

import java.util.*;
import java.util.stream.*;

public class InsuranceAnalysis {
    public static void main(String[] args) {

        List<Claim> claims = Arrays.asList(
                new Claim("Health", 5000),
                new Claim("Health", 7000),
                new Claim("Vehicle", 10000),
                new Claim("Vehicle", 8000),
                new Claim("Life", 20000)
        );

        Map<String, Double> avgClaims =
                claims.stream()
                        .collect(Collectors.groupingBy(
                                c -> c.type,
                                Collectors.averagingDouble(c -> c.amount)
                        ));

        avgClaims.forEach((type, avg) ->
                System.out.println(type + " → Avg: " + avg));
    }
}