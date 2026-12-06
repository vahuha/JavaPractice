package ru.mirea.lab22;

// стек на массиве: элементы добавляются и извлекаются с вершины (LIFO)
public class ArrayStack {
    private double[] arr;
    private int top;
    private int capacity;

    public ArrayStack(int size) {
        arr = new double[size];
        capacity = size;
        top = -1;
    }

    // добавление на вершину
    public void push(double x) {
        if (isFull()) {
            throw new IllegalStateException("Стек переполнен");
        }
        arr[++top] = x;
    }

    // извлечение с вершины, top не может стать меньше -1
    public double pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        }
        return arr[top--];
    }

    // количество элементов
    public int getSize() {
        return top + 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }
}
