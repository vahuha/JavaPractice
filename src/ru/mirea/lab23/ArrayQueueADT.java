package ru.mirea.lab23;

// Очередь как абстрактный тип данных: ссылка на экземпляр очереди передается в методы явно
// Модель: a[1]..a[n] - элементы очереди, a[1] - первый (голова), a[n] - последний (хвост)
// Инвариант: n >= 0, для всех i = 1..n: a[i] != null
public class ArrayQueueADT {
    // поля закрыты, изменить их можно только через методы класса
    private Object[] elements = new Object[5];
    private int head = 0;
    private int size = 0;

    // Пред: queue != null, element != null
    // Пост: n' = n + 1, a'[n'] = element, a'[i] = a[i] для i = 1..n
    public static void enqueue(ArrayQueueADT queue, Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null");
        }
        ensureCapacity(queue, queue.size + 1);
        queue.elements[(queue.head + queue.size) % queue.elements.length] = element;
        queue.size++;
    }

    private static void ensureCapacity(ArrayQueueADT queue, int capacity) {
        if (capacity <= queue.elements.length) {
            return;
        }
        Object[] newElements = new Object[queue.elements.length * 2];
        for (int i = 0; i < queue.size; i++) {
            newElements[i] = queue.elements[(queue.head + i) % queue.elements.length];
        }
        queue.elements = newElements;
        queue.head = 0;
    }

    // Пред: queue != null, n > 0
    // Пост: R = a[1], n' = n, a'[i] = a[i] для i = 1..n
    public static Object element(ArrayQueueADT queue) {
        if (queue.size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return queue.elements[queue.head];
    }

    // Пред: queue != null, n > 0
    // Пост: R = a[1], n' = n - 1, a'[i] = a[i + 1] для i = 1..n'
    public static Object dequeue(ArrayQueueADT queue) {
        Object result = element(queue);
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return result;
    }

    // Пред: queue != null
    // Пост: R = n, очередь не изменилась
    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }

    // Пред: queue != null
    // Пост: R = (n == 0), очередь не изменилась
    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }

    // Пред: queue != null
    // Пост: n' = 0
    public static void clear(ArrayQueueADT queue) {
        queue.elements = new Object[5];
        queue.head = 0;
        queue.size = 0;
    }
}
