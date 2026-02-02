package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class PhoneBookTest {
    private static PhoneBook phoneBook;

    @BeforeEach
    public void setUp() {
        phoneBook = new PhoneBook();
    }

    @Test
    @DisplayName("Добавление одного номера в телефонную книгу")
    public void givenNameAndPhone_whenAdd_thenReturnOne() {
        String name = "Иван Петров";
        String phone = "+7(913)245-67-89";
        int expectedPhonesAmount = 1;

        int phonesAmount = phoneBook.add(name, phone);

        Assertions.assertEquals(expectedPhonesAmount, phonesAmount);
    }

    @Test
    @DisplayName("Добавление двух номеров в телефонную книгу")
    public void givenTwoNamesAndPhones_whenAdd_thenReturnCorrectAmounts() {
        String name1 = "Иван Петров";
        String phone1 = "+7(913)245-67-89";
        String name2 = "Мария Волкова";
        String phone2 = "+7(906)333‑33‑33";
        int firstExpectedPhonesAmount = 1;
        int secondExpectedPhonesAmount = 2;

        int firstPhonesAmount = phoneBook.add(name1, phone1);
        int secondPhonesAmount = phoneBook.add(name2, phone2);

        Assertions.assertEquals(firstExpectedPhonesAmount, firstPhonesAmount);
        Assertions.assertEquals(secondExpectedPhonesAmount, secondPhonesAmount);
    }

    @Test
    @DisplayName("Поиск имени по телефону")
    public void givenPhone_whenFindByPhone_thenReturnName() {
        String name = "Иван Петров";
        String phone = "+7(913)245-67-89";
        phoneBook.add(name, phone);

        String returnedName = phoneBook.findByPhone(phone);

        Assertions.assertEquals(name, returnedName);
    }

    @Test
    @DisplayName("При поиске по несуществующему номеру возвращается пустая строка")
    public void givenNonExistentPhone_whenFindByPhone_thenReturnEmptyString() {
        String name = "Иван Петров";
        String phone = "+7(913)245-67-89";
        phoneBook.add(name, phone);
        String nonExistentPhone = "+7(906)333‑33‑33";

        String returnedName = phoneBook.findByPhone(nonExistentPhone);

        Assertions.assertEquals("", returnedName);
    }

    @Test
    @DisplayName("Поиск номера телефона по имени")
    public void givenName_whenFindByName_thenReturnPhone() {
        String name = "Иван Петров";
        String phone = "+7(913)245-67-89";
        phoneBook.add(name, phone);

        String returnedPhone = phoneBook.findByName(name);

        Assertions.assertEquals(phone, returnedPhone);
    }

    @Test
    @DisplayName("При поиске по несуществующему имени возвращается пустая строка")
    public void givenNonExistentName_whenFindByName_thenReturnEmptyString() {
        String name = "Иван Петров";
        String phone = "+7(913)245-67-89";
        phoneBook.add(name, phone);
        String nonExistentName = "Мария Волкова";

        String returnedPhone = phoneBook.findByName(nonExistentName);

        Assertions.assertEquals("", returnedPhone);
    }

    @Test
    @DisplayName("Имена выводятся в алфавитном порядке")
    public void whenPrintAllNames_thenReturnSortedNames() {
        phoneBook.add("Петров Иван", "+7(913)245-67-89");
        phoneBook.add("Волкова Мария", "+7(954)333-33-33");
        phoneBook.add("Иванов Петр", "+7(903)444-44-44");
        List<String> namesExpected = Arrays.asList(
            "Волкова Мария", "Иванов Петр", "Петров Иван"
        );

        List<String> names = phoneBook.printAllNames();

        Assertions.assertEquals(namesExpected, names);
    }
}
