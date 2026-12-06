package ru.mirea.lab28.task3;

public class DoubleHashTableTest {
    public static void main(String[] args) {
        DoubleHashTable table = new DoubleHashTable(7);
        table.put(0.15, "a");
        table.put(0.52, "b");
        table.put(0.99, "c");
        table.put(3.14, "pi");
        table.put(2.718, "e");
        table.put(-1.5, "минус полтора");
        table.put(100.25, "сто с четвертью");
        System.out.println("Размер: " + table.size());
        table.print();

        System.out.println();
        System.out.println("get(3.14) = " + table.get(3.14));
        System.out.println("get(0.52) = " + table.get(0.52));
        System.out.println("get(7.0) = " + table.get(7.0));

        table.put(3.14, "число пи");
        System.out.println("После замены get(3.14) = " + table.get(3.14));

        System.out.println("remove(0.99): " + table.remove(0.99));
        System.out.println("containsKey(0.99): " + table.containsKey(0.99));
        System.out.println("Размер: " + table.size());
        table.print();
    }
}
