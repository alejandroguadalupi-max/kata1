package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Alejandro", LocalDate.of(2004, 3, 15));
        System.out.println("Name: " + person.name());
        System.out.println("Birthday: " + person.birthday());
        System.out.println("Age: " + person.age());
    }
}