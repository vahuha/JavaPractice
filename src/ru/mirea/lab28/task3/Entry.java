package ru.mirea.lab28.task3;

// элемент цепочки: вещественный ключ, значение и ссылка на следующий элемент
public class Entry {
    double key;
    String value;
    Entry next;

    public Entry(double key, String value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}
