package ru.mirea.lab28.task3;

// хеш-таблица с вещественными ключами (метод цепочек)
public class DoubleHashTable {
    private Entry[] table;
    private int size;

    public DoubleHashTable(int capacity) {
        table = new Entry[capacity];
        size = 0;
    }

    // хеш-функция по Седжвику: ключ из [0, 1) умножается на M и округляется вниз;
    // для остальных ключей двоичное представление числа берется как целое по модулю M
    private int hash(double key) {
        int m = table.length;
        if (key >= 0 && key < 1) {
            return (int) (key * m);
        }
        long bits = Double.doubleToLongBits(key);
        int h = (int) (bits ^ (bits >>> 32));
        return Math.abs(h % m);
    }

    // добавление или замена значения по ключу
    public void put(double key, String value) {
        int index = hash(key);
        Entry current = table[index];
        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Entry entry = new Entry(key, value);
        entry.next = table[index];
        table[index] = entry;
        size++;
    }

    // значение по ключу, null - если ключа нет
    public String get(double key) {
        Entry current = table[hash(key)];
        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(double key) {
        return get(key) != null;
    }

    // удаление по ключу
    public boolean remove(double key) {
        int index = hash(key);
        Entry current = table[index];
        Entry prev = null;
        while (current != null) {
            if (current.key == key) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void print() {
        for (int i = 0; i < table.length; i++) {
            System.out.print("[" + i + "]");
            Entry current = table[i];
            while (current != null) {
                System.out.print(" -> " + current.key + "=" + current.value);
                current = current.next;
            }
            System.out.println();
        }
    }
}
