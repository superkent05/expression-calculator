package com.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Интеграционное тестирование калькулятора")
class IntegrationTest {

    @Test
    @DisplayName("Комплексное выражение со всеми операциями должно вычисляться корректно")
    void complexExpressionWithAllOperations_ShouldCalculateCorrectly() {
        String expression = "(2 + 3) * 4 - 10 / 2 + 2 ^ 3";
        ExpressionCalculator calculator = new ExpressionCalculator(expression);
        double result = calculator.calculate();

        // (2+3)*4 = 20, 10/2 = 5, 2^3 = 8 → 20 - 5 + 8 = 23
        assertEquals(23.0, result, 0.001,
                "Комплексное выражение должно вычисляться корректно");
    }

    @Test
    @DisplayName("Выражение с вложенными скобками должно вычисляться корректно")
    void expressionWithNestedParentheses_ShouldCalculateCorrectly() {
        String expression = "((2 + 3) * (4 - 1)) / (2 + 1)";
        ExpressionCalculator calculator = new ExpressionCalculator(expression);
        double result = calculator.calculate();

        // (2+3)=5, (4-1)=3, 5*3=15, (2+1)=3, 15/3=5
        assertEquals(5.0, result, 0.001,
                "Выражение с вложенными скобками должно вычисляться корректно");
    }

    @Test
    @DisplayName("Выражение с унарными операторами и скобками должно вычисляться корректно")
    void expressionWithUnaryOperatorsAndParentheses_ShouldCalculateCorrectly() {
        String expression = "-(2 + 3) + +(+5 - 2)";
        ExpressionCalculator calculator = new ExpressionCalculator(expression);
        double result = calculator.calculate();

        // -(5) + +(3) = -5 + 3 = -2
        assertEquals(-2.0, result, 0.001,
                "Выражение с унарными операторами и скобками должно вычисляться корректно");
    }

    @Test
    @DisplayName("Комбинация утилит и калькулятора должна работать корректно")
    void combinationOfUtilsAndCalculator_ShouldWorkTogether() {
        String expression = "(2 + 3) * 4";

        // Проверяем утилитами
        assertTrue(CalculatorUtils.hasValidParentheses(expression));
        assertTrue(CalculatorUtils.containsOnlyValidCharacters(expression));

        // Проверяем вычисление
        ExpressionCalculator calculator = new ExpressionCalculator(expression);
        double result = calculator.calculate();

        assertEquals(20.0, result, 0.001,
                "Комбинация утилит и калькулятора должна работать корректно");
    }

    @Test
    @DisplayName("Некорректное выражение должно быть обнаружено утилитами и калькулятором")
    void invalidExpression_ShouldBeDetectedByBothUtilsAndCalculator() {
        String expression = "(2 + 3 * 4";

        // Утилиты должны обнаружить проблему
        assertFalse(CalculatorUtils.hasValidParentheses(expression));

        // Калькулятор должен бросить исключение
        ExpressionCalculator calculator = new ExpressionCalculator(expression);
        assertThrows(ExpressionException.class, calculator::calculate);
    }
}