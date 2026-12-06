package ru.mirea.lab28.task2;

import java.util.HashMap;
import java.util.Map;

// задание 2: программа ничего не выводит на экран и не читает с клавиатуры
public class Solution {
    // 10 записей (фамилия, имя): ключ - фамилия, значение - имя
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<String, String>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Петр");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Алексей");
        map.put("Кузнецов", "Петр");
        map.put("Попов", "Иван");
        map.put("Волков", "Сергей");
        map.put("Соколов", "Алексей");
        map.put("Морозов", "Дмитрий");
        map.put("Новиков", "Андрей");
        return map;
    }

    // количество людей, имя которых встречается больше одного раза
    public static int getSameFirstNameCount(Map<String, String> map) {
        int count = 0;
        for (String name : map.values()) {
            int same = 0;
            for (String other : map.values()) {
                if (name.equals(other)) {
                    same++;
                }
            }
            if (same > 1) {
                count++;
            }
        }
        return count;
    }

    // количество людей, фамилия которых встречается больше одного раза
    // фамилия - ключ HashMap, а ключи не повторяются, поэтому результат всегда 0
    public static int getSameLastNameCount(Map<String, String> map) {
        int count = 0;
        for (String surname : map.keySet()) {
            int same = 0;
            for (String other : map.keySet()) {
                if (surname.equals(other)) {
                    same++;
                }
            }
            if (same > 1) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        HashMap<String, String> map = createMap();
        int sameFirstNames = getSameFirstNameCount(map);
        int sameLastNames = getSameLastNameCount(map);
    }
}
