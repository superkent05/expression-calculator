package com.calculator;

/**
 * Калькулятор математических выражений с проверкой корректности.
 * Поддерживает основные арифметические операции, скобки и унарные операторы.
 */
public class ExpressionCalculator {
    private final String expression;
    private int position;
    private char currentChar;

    /**
     * Создает новый калькулятор для указанного выражения
     *
     * @param expression математическое выражение для вычисления
     * @throws ExpressionException если выражение null или пустое
     */
    public ExpressionCalculator(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new ExpressionException("Выражение не может быть null или пустым");
        }

        this.expression = expression.replaceAll("\\s+", "");
        this.position = 0;
        advance();
    }

    /**
     * Вычисляет значение математического выражения
     *
     * @return результат вычисления
     * @throws ExpressionException если выражение содержит синтаксические ошибки
     */
    public double calculate() {
        double result = parseExpression();

        if (position < expression.length()) {
            throw new ExpressionException("Неожиданный символ: '" + currentChar + "' в позиции " + position);
        }

        return result;
    }

    /**
     * Парсит выражение на уровне сложения и вычитания
     *
     * @return результат выражения
     */
    private double parseExpression() {
        double result = parseTerm();

        while (position <= expression.length()) {
            if (currentChar == '+') {
                advance();
                result += parseTerm();
            } else if (currentChar == '-') {
                advance();
                result -= parseTerm();
            } else {
                break;
            }
        }

        return result;
    }

    /**
     * Парсит выражение на уровня умножения и деления
     *
     * @return результат терма
     */
    private double parseTerm() {
        double result = parseFactor();

        while (position <= expression.length()) {
            if (currentChar == '*') {
                advance();
                result *= parseFactor();
            } else if (currentChar == '/') {
                advance();
                double divisor = parseFactor();
                if (divisor == 0) {
                    throw new ExpressionException("Деление на ноль");
                }
                result /= divisor;
            } else {
                break;
            }
        }

        return result;
    }

    /**
     * Парсит фактор (возведение в степень)
     *
     * @return результат фактора
     */
    private double parseFactor() {
        double result = parsePower();

        while (position <= expression.length()) {
            if (currentChar == '^') {
                advance();
                result = Math.pow(result, parsePower());
            } else {
                break;
            }
        }

        return result;
    }

    /**
     * Парсит степень (унарные операторы, числа, скобки)
     *
     * @return результат степени
     */
    private double parsePower() {
        if (position > expression.length()) {
            throw new ExpressionException("Неожиданный конец выражения");
        }

        if (currentChar == '-') {
            advance();
            return -parsePower();
        }

        if (currentChar == '+') {
            advance();
            return parsePower();
        }

        if (currentChar == '(') {
            advance();
            double result = parseExpression();

            if (currentChar != ')') {
                throw new ExpressionException("Ожидается закрывающая скобка");
            }

            advance();
            return result;
        }

        if (Character.isDigit(currentChar) || currentChar == '.') {
            return parseNumber();
        }

        throw new ExpressionException("Неожиданный символ: '" + currentChar + "' в позиции " + position);
    }

    /**
     * Парсит числовое значение из выражения
     *
     * @return числовое значение
     */
    private double parseNumber() {
        int startPos = position - 1;
        boolean hasDecimalPoint = false;

        while (position <= expression.length()) {
            if (Character.isDigit(currentChar)) {
                advance();
            } else if (currentChar == '.' && !hasDecimalPoint) {
                hasDecimalPoint = true;
                advance();
            } else {
                break;
            }
        }

        String numberStr = expression.substring(startPos, position - 1);

        try {
            return Double.parseDouble(numberStr);
        } catch (NumberFormatException e) {
            throw new ExpressionException("Некорректный формат числа: " + numberStr, e);
        }
    }

    /**
     * Переходит к следующему символу выражения
     */
    private void advance() {
        if (position < expression.length()) {
            currentChar = expression.charAt(position);
            position++;
        } else {
            currentChar = '\0';
            position++;
        }
    }
}