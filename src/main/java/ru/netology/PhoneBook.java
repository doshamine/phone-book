package ru.netology;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private Map<String, String> phoneBook = new HashMap<>();

    public int add(String name, String phone) {
        phoneBook.put(name, phone);
        return phoneBook.size();
    }

    public String findByPhone(String phone) {
        for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
            if (entry.getValue().equals(phone)) {
                return entry.getKey();
            }
        }
        return "";
    }

    public String findByName(String name) {
        if (!phoneBook.containsKey(name)) {
            return "";
        }

        return phoneBook.get(name);
    }

    public List<String> printAllNames() {
        return phoneBook.keySet().stream()
                                 .sorted()
                                 .toList();
    }
}
