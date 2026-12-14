package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person alejandro = new Person("Alejandro", LocalDate.of(2004, 3, 15));
        System.out.println("Name: " + alejandro.name());
        System.out.println("Birthday: " + alejandro.birthday());
        System.out.println("Age: " + alejandro.age());
    }
}