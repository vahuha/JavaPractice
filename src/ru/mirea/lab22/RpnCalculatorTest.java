package ru.mirea.lab22;

import java.util.Scanner;

public class RpnCalculatorTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("RPN-калькулятор. Элементы вводятся через пробел, например: 2 3 4 * +");

        while (true) {
            System.out.println();
            System.out.print("Выражение (Enter - выход): ");
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                System.out.println("Выход");
                return;
            }
            try {
                System.out.println("Результат: " + RpnCalculator.calculate(line));
            } catch (IllegalStateException | IllegalArgumentException | ArithmeticException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
