package com.calculator;

import java.util.Scanner;

/**
 * Главный класс приложения калькулятора
 */
public class CalculatorApp {

    /**
     * Точка входа в приложение
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Калькулятор математических выражений ===");
        System.out.println("Поддерживаемые операции: +, -, *, /, ^, скобки");
        System.out.println("Введите выражение или 'exit' для выхода:");
        System.out.println();

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            if (input.isEmpty()) {
                continue;
            }

            try {
                ExpressionCalculator calculator = new ExpressionCalculator(input);
                double result = calculator.calculate();
                System.out.println("Результат: " + result);
            } catch (ExpressionException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
        System.out.println("Программа завершена. До свидания!");
    }
}