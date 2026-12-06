package ru.mirea.lab27;

// элемент словаря: ключ, значение и ссылка на следующий элемент с тем же хешем (цепочка)
public class Node {
    String key;
    int value;
    Node next;

    public Node(String key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }

    public String getKey() {
        return key;
    }

    public int getValue() {
        return value;
    }
}
