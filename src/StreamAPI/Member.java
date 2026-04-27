package StreamAPI;

import java.time.*;

public class Member {
    public String name;
    public LocalDate expiryDate;

    public Member(String name, LocalDate expiryDate) {
        this.name = name;
        this.expiryDate = expiryDate;
    }
}