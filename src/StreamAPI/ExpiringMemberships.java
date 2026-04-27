package StreamAPI;

import java.time.*;
import java.util.*;

public class ExpiringMemberships {
    public static void main(String[] args) {

        List<Member> members = Arrays.asList(
                new Member("Aman", LocalDate.now().plusDays(10)),
                new Member("Riya", LocalDate.now().plusDays(40)),
                new Member("Rahul", LocalDate.now().plusDays(20))
        );

        LocalDate today = LocalDate.now();

        members.stream()
                .filter(m -> m.expiryDate.isBefore(today.plusDays(30)))
                .forEach(m -> System.out.println(m.name + " expires on " + m.expiryDate));
    }
}