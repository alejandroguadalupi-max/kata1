package software.ulpgc.katas;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public record Person(String name, LocalDate birthday) {
    public Person {
        Objects.requireNonNull(name, "name is required");
        Objects.requireNonNull(birthday, "birthday is required");
    }

    public int age() {
        return Period.between(birthday, LocalDate.now()).getYears();
    }
}