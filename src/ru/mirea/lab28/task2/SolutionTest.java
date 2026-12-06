package ru.mirea.lab28.task2;

import java.util.HashMap;

// проверка методов Solution (сама Solution по условию ничего не выводит)
public class SolutionTest {
    public static void main(String[] args) {
        HashMap<String, String> map = Solution.createMap();
        System.out.println("Записей: " + map.size());
        System.out.println(map);
        System.out.println("Людей с одинаковыми именами: " + Solution.getSameFirstNameCount(map));
        System.out.println("Людей с одинаковыми фамилиями: " + Solution.getSameLastNameCount(map));
    }
}
