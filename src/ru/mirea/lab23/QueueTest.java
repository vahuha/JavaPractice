package ru.mirea.lab23;

// Тестирование ArrayQueue:
// добавление элементов, циклическое использование массива,
// увеличение вместимости, извлечение элементов и очистка очереди
public class QueueTest {

    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue();

        // Добавление элементов
        for (int i = 1; i <= 4; i++) {
            queue.enqueue(i);
        }

        System.out.println("Первый элемент: " + queue.element()
                + ", размер: " + queue.size());

        // Удаление двух элементов
        System.out.println("Извлечено: "
                + queue.dequeue() + ", " + queue.dequeue());

        // Добавление элементов: циклическое использование массива
        // и увеличение его вместимости
        for (int i = 5; i <= 9; i++) {
            queue.enqueue(i);
        }

        // Извлечение всех элементов
        System.out.print("Извлечены все (размер "
                + queue.size() + "): ");

        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }

        System.out.println();

        // Проверка добавления null
        try {
            queue.enqueue(null);
        } catch (IllegalArgumentException e) {
            System.out.println("enqueue(null): " + e.getMessage());
        }

        // Проверка очистки очереди
        queue.enqueue("a");
        queue.clear();

        System.out.println("После clear: размер "
                + queue.size() + ", пустота: " + queue.isEmpty());
    }
}