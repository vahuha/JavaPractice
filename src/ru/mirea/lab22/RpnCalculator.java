package ru.mirea.lab22;

// калькулятор выражений в обратной польской записи (RPN)
public class RpnCalculator {
    public static double calculate(String expression) {
        String trimmed = expression.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("Пустое выражение");
        }
        // элементы выражения разделяются пробелами
        String[] tokens = trimmed.split("\\s+");
        ArrayStack stack = new ArrayStack(tokens.length);

        for (String token : tokens) {
            if (isOperation(token)) {
                // сначала извлекается правый операнд, затем левый
                double b = stack.pop();
                double a = stack.pop();
                stack.push(apply(a, b, token));
            } else {
                try {
                    stack.push(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Неизвестный элемент: " + token);
                }
            }
        }

        // в конце в стеке должно остаться ровно одно число - результат
        if (stack.getSize() != 1) {
            throw new IllegalArgumentException("Не хватает операций: в стеке осталось " + stack.getSize() + " чисел");
        }
        return stack.pop();
    }

    private static boolean isOperation(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    private static double apply(double a, double b, String operation) {
        switch (operation) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            default:
                if (b == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                return a / b;
        }
    }
}
