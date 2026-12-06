package ru.mirea.lab23;

// Очередь как класс: ссылка на экземпляр передается неявно (this)
// Модель: a[1]..a[n] - элементы очереди, a[1] - первый (голова), a[n] - последний (хвост)
// Инвариант: n >= 0, для всех i = 1..n: a[i] != null
public class ArrayQueue {
    private Object[] elements = new Object[5];
    private int head = 0;
    private int size = 0;

    // Пред: element != null
    // Пост: n' = n + 1, a'[n'] = element, a'[i] = a[i] для i = 1..n
    public void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Нельзя добавить null");
        }
        ensureCapacity(size + 1);
        elements[(head + size) % elements.length] = element;
        size++;
    }

    private void ensureCapacity(int capacity) {
        if (capacity <= elements.length) {
            return;
        }
        Object[] newElements = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(head + i) % elements.length];
        }
        elements = newElements;
        head = 0;
    }

    // Пред: n > 0
    // Пост: R = a[1], n' = n, a'[i] = a[i] для i = 1..n
    public Object element() {
        if (size == 0) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }

    // Пред: n > 0
    // Пост: R = a[1], n' = n - 1, a'[i] = a[i + 1] для i = 1..n'
    public Object dequeue() {
        Object result = element();
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    // Пред: true
    // Пост: R = n, очередь не изменилась
    public int size() {
        return size;
    }

    // Пред: true
    // Пост: R = (n == 0), очередь не изменилась
    public boolean isEmpty() {
        return size == 0;
    }

    // Пред: true
    // Пост: n' = 0
    public void clear() {
        elements = new Object[5];
        head = 0;
        size = 0;
    }
}
