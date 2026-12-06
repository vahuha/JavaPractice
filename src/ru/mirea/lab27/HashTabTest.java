package ru.mirea.lab27;

// задания 2 и 3: словарь из 10 элементов, поиск по ключу и удаление
public class HashTabTest {
    public static void main(String[] args) {
        Node[] table = HashTab.hashtabInit(HashTab.SIZE);

        String[] keys = {"Москва", "Казань", "Омск", "Тула", "Сочи",
                "Пермь", "Самара", "Курск", "Тверь", "Рязань"};
        int[] values = {1147, 1005, 1716, 1146, 1838, 1723, 1586, 1032, 1135, 1095};
        for (int i = 0; i < keys.length; i++) {
            HashTab.hashtabAdd(table, keys[i], values[i]);
        }
        System.out.println("Словарь из 10 элементов (ключ = город, значение = год основания):");
        HashTab.hashtabPrint(table);

        System.out.println();
        String[] searchKeys = {"Тула", "Самара", "Воронеж"};
        for (String key : searchKeys) {
            Node found = HashTab.hashtabLookup(table, key);
            if (found != null) {
                System.out.println("Поиск \"" + key + "\": найден, значение = " + found.getValue()
                        + ", ячейка " + HashTab.hashtabHash(key, table.length));
            } else {
                System.out.println("Поиск \"" + key + "\": не найден");
            }
        }

        System.out.println();
        System.out.println("Удаление \"Тула\": " + HashTab.hashtabDelete(table, "Тула"));
        System.out.println("Удаление \"Воронеж\": " + HashTab.hashtabDelete(table, "Воронеж"));
        System.out.println("Поиск \"Тула\" после удаления: "
                + (HashTab.hashtabLookup(table, "Тула") == null ? "не найден" : "найден"));
        System.out.println("Таблица после удаления:");
        HashTab.hashtabPrint(table);
    }
}
