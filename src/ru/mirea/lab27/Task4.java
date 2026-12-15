package ru.mirea.lab27;

import java.util.NavigableSet;
import java.util.TreeSet;

// задание 4: множество из 10 элементов с приоритетным извлечением
public class Task4 {
    public static void main(String[] args) {
        NavigableSet<Integer> queue = new TreeSet<>();

        int[] numbers = {42, 7, 19, 3, 88, 25, 61, 14, 5, 30};

        for (int n : numbers) {
            queue.add(n);
        }

        System.out.println("Добавлено элементов: " + queue.size());
        System.out.println("Первый по приоритету: " + queue.first());

        System.out.print("Извлечены 4 элемента: ");
        for (int i = 0; i < 4; i++) {
            System.out.print(queue.pollFirst() + " ");
        }

        System.out.println();
        System.out.println("Осталось элементов: " + queue.size());
    }
}