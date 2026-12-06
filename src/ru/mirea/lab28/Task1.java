package ru.mirea.lab28;

import java.util.HashSet;
import java.util.TreeSet;

// задание 1: преобразование HashSet в TreeSet
public class Task1 {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<String>();
        set.add("geeks");
        set.add("practice");
        set.add("contribute");
        set.add("ide");
        set.add("java");
        set.add("ide"); // повтор не добавится
        System.out.println("HashSet (порядок не гарантируется): " + set);

        // TreeSet хранит элементы в отсортированном виде (красно-черное дерево)
        TreeSet<String> treeSet = new TreeSet<String>(set);
        System.out.println("TreeSet (отсортирован): " + treeSet);
        System.out.println("Первый: " + treeSet.first() + ", последний: " + treeSet.last());
    }
}
