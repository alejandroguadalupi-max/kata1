package software.ulpgc.katas;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void baby_born_today_is_zero_years_old() {
        Person baby = new Person("Bebé", LocalDate.now());
        assertEquals(0, baby.age());
    }

    @Test
    void adult_has_his_age() {
        Person adult = new Person("Ana", LocalDate.now().minusYears(20).minusMonths(3));
        assertEquals(20, adult.age());
    }

    @Test
    void birthday_today_counts_the_new_year() {
        Person person = new Person("Luis", LocalDate.now().minusYears(30));
        assertEquals(30, person.age());
    }

    @Test
    void day_before_birthday_is_still_one_year_less() {
        Person person = new Person("Luis", LocalDate.now().minusYears(30).plusDays(1));
        assertEquals(29, person.age());
    }

    @Test
    void leap_years_do_not_add_extra_years() {
        Person person = new Person("Carmen", LocalDate.now().minusYears(80).plusDays(1));
        assertEquals(79, person.age());
    }

    @Test
    void person_without_name_is_rejected() {
        assertThrows(NullPointerException.class, () -> new Person(null, LocalDate.now()));
    }

    @Test
    void person_without_birthday_is_rejected() {
        assertThrows(NullPointerException.class, () -> new Person("Ana", null));
    }
}