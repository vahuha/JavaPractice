package ru.mirea.lab27;

import java.util.PriorityQueue;

// задание 4: очередь с приоритетом из 10 элементов
public class Task4 {
    public static void main(String[] args) {
        // по умолчанию первым извлекается наименьший элемент (очередь с возрастающим приоритетом)
        PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
        int[] numbers = {42, 7, 19, 3, 88, 25, 61, 14, 5, 30};
        for (int n : numbers) {
            queue.add(n);
        }
        System.out.println("Добавлено элементов: " + queue.size());
        System.out.println("Первый по приоритету (peek): " + queue.peek());

        System.out.print("Извлечены 4 элемента (poll): ");
        for (int i = 0; i < 4; i++) {
            System.out.print(queue.poll() + " ");
        }
        System.out.println();
        System.out.println("Осталось элементов: " + queue.size());
    }
}
