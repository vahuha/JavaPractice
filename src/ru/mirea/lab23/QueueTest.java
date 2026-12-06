package ru.mirea.lab23;

// тесты трех реализаций очереди по одному сценарию:
// добавить 1..4, извлечь 2 элемента, добавить 5..9 (массив заполнится "по кругу" и расширится),
// извлечь все, проверить пустую очередь и очистку
public class QueueTest {
    public static void testModule() {
        System.out.println("=== ArrayQueueModule ===");
        for (int i = 1; i <= 4; i++) {
            ArrayQueueModule.enqueue(i);
        }
        System.out.println("Первый элемент: " + ArrayQueueModule.element() + ", размер: " + ArrayQueueModule.size());
        System.out.println("Извлечено: " + ArrayQueueModule.dequeue() + ", " + ArrayQueueModule.dequeue());
        for (int i = 5; i <= 9; i++) {
            ArrayQueueModule.enqueue(i);
        }
        System.out.print("Извлечены все (размер " + ArrayQueueModule.size() + "): ");
        while (!ArrayQueueModule.isEmpty()) {
            System.out.print(ArrayQueueModule.dequeue() + " ");
        }
        System.out.println();
        try {
            ArrayQueueModule.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("dequeue на пустой очереди: " + e.getMessage());
        }
        ArrayQueueModule.enqueue("a");
        ArrayQueueModule.enqueue("b");
        ArrayQueueModule.clear();
        System.out.println("После clear: размер " + ArrayQueueModule.size() + ", пуста: " + ArrayQueueModule.isEmpty());
    }

    public static void testADT() {
        System.out.println("=== ArrayQueueADT ===");
        // две независимые очереди
        ArrayQueueADT q1 = new ArrayQueueADT();
        ArrayQueueADT q2 = new ArrayQueueADT();
        for (int i = 1; i <= 4; i++) {
            ArrayQueueADT.enqueue(q1, i);
        }
        ArrayQueueADT.enqueue(q2, "x");
        System.out.println("Первый элемент q1: " + ArrayQueueADT.element(q1) + ", размер q1: " + ArrayQueueADT.size(q1));
        System.out.println("Размер q2: " + ArrayQueueADT.size(q2));
        System.out.println("Извлечено из q1: " + ArrayQueueADT.dequeue(q1) + ", " + ArrayQueueADT.dequeue(q1));
        for (int i = 5; i <= 9; i++) {
            ArrayQueueADT.enqueue(q1, i);
        }
        System.out.print("Извлечены все из q1 (размер " + ArrayQueueADT.size(q1) + "): ");
        while (!ArrayQueueADT.isEmpty(q1)) {
            System.out.print(ArrayQueueADT.dequeue(q1) + " ");
        }
        System.out.println();
        try {
            ArrayQueueADT.element(q1);
        } catch (IllegalStateException e) {
            System.out.println("element на пустой очереди: " + e.getMessage());
        }
        ArrayQueueADT.clear(q2);
        System.out.println("q2 после clear: размер " + ArrayQueueADT.size(q2) + ", пуста: " + ArrayQueueADT.isEmpty(q2));
    }

    public static void testClass() {
        System.out.println("=== ArrayQueue ===");
        ArrayQueue queue = new ArrayQueue();
        for (int i = 1; i <= 4; i++) {
            queue.enqueue(i);
        }
        System.out.println("Первый элемент: " + queue.element() + ", размер: " + queue.size());
        System.out.println("Извлечено: " + queue.dequeue() + ", " + queue.dequeue());
        for (int i = 5; i <= 9; i++) {
            queue.enqueue(i);
        }
        System.out.print("Извлечены все (размер " + queue.size() + "): ");
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue() + " ");
        }
        System.out.println();
        try {
            queue.enqueue(null);
        } catch (IllegalArgumentException e) {
            System.out.println("enqueue(null): " + e.getMessage());
        }
        queue.enqueue("a");
        queue.clear();
        System.out.println("После clear: размер " + queue.size() + ", пуста: " + queue.isEmpty());
    }

    public static void main(String[] args) {
        testModule();
        System.out.println();
        testADT();
        System.out.println();
        testClass();
    }
}
