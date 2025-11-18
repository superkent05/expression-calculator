package com.calculator;

/**
 * Утилитарный класс для работы с математическими выражениями
 */
public final class CalculatorUtils {

    private CalculatorUtils() {
        // Утилитарный класс
    }

    /**
     * Проверяет корректность скобок в выражении
     *
     * @param expression выражение для проверки
     * @return true если скобки расставлены корректно
     */
    public static boolean hasValidParentheses(String expression) {
        if (expression == null) return false;

        int balance = 0;
        for (char c : expression.toCharArray()) {
            if (c == '(') balance++;
            if (c == ')') balance--;
            if (balance < 0) return false;
        }

        return balance == 0;
    }

    /**
     * Проверяет содержит ли выражение только допустимые символы
     *
     * @param expression выражение для проверки
     * @return true если выражение содержит только допустимые символы
     */
    public static boolean containsOnlyValidCharacters(String expression) {
        if (expression == null) return false;

        String cleaned = expression.replaceAll("\\s+", "");
        return cleaned.matches("[0-9+\\-*/.^()]+");
    }
}