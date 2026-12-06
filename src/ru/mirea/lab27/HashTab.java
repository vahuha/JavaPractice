package ru.mirea.lab27;

// словарь на базе хеш-таблицы: массив цепочек (метод цепочек для разрешения коллизий)
public class HashTab {
    public static final int SIZE = 11;

    // хеш-функция: полиномиальный хеш строки, приведенный к диапазону 0..size-1
    public static int hashtabHash(String key, int size) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = h * 31 + key.charAt(i);
        }
        // h может стать отрицательным из-за переполнения int
        return Math.abs(h % size);
    }

    // создание пустой таблицы: все цепочки пустые (null)
    public static Node[] hashtabInit(int size) {
        Node[] table = new Node[size];
        for (int i = 0; i < size; i++) {
            table[i] = null;
        }
        return table;
    }

    // добавление пары ключ-значение; если ключ уже есть, значение заменяется
    public static void hashtabAdd(Node[] table, String key, int value) {
        int index = hashtabHash(key, table.length);
        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        // новый элемент ставится в начало цепочки
        Node node = new Node(key, value);
        node.next = table[index];
        table[index] = node;
    }

    // поиск элемента по ключу, null - если не найден
    public static Node hashtabLookup(Node[] table, String key) {
        int index = hashtabHash(key, table.length);
        Node current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    // удаление элемента по ключу
    public static boolean hashtabDelete(Node[] table, String key) {
        int index = hashtabHash(key, table.length);
        Node current = table[index];
        Node prev = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    // вывод таблицы по ячейкам
    public static void hashtabPrint(Node[] table) {
        for (int i = 0; i < table.length; i++) {
            System.out.print("[" + i + "]");
            Node current = table[i];
            while (current != null) {
                System.out.print(" -> " + current.key + "=" + current.value);
                current = current.next;
            }
            System.out.println();
        }
    }
}
