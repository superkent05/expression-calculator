package com.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование калькулятора математических выражений")
class ExpressionCalculatorTest {

    @Test
    @DisplayName("Создание калькулятора с null выражением должно бросать исключение")
    void constructorWithNullExpression_ShouldThrowException() {
        assertThrows(ExpressionException.class, () -> new ExpressionCalculator(null));
    }

    @Test
    @DisplayName("Создание калькулятора с пустым выражением должно бросать исключение")
    void constructorWithEmptyExpression_ShouldThrowException() {
        assertThrows(ExpressionException.class, () -> new ExpressionCalculator(""));
    }

    @Test
    @DisplayName("Создание калькулятора с выражением из пробелов должно бросать исключение")
    void constructorWithWhitespaceExpression_ShouldThrowException() {
        assertThrows(ExpressionException.class, () -> new ExpressionCalculator("   "));
    }

    @ParameterizedTest
    @DisplayName("Корректные выражения должны вычисляться правильно")
    @CsvSource({
            "2 + 3, 5.0",
            "10 - 4, 6.0",
            "3 * 4, 12.0",
            "15 / 3, 5.0",
            "2 ^ 3, 8.0",
            "(2 + 3) * 4, 20.0",
            "2 + 3 * 4, 14.0",
            "-5 + 10, 5.0",
            "+5 + 10, 15.0",
            "2.5 * 2, 5.0",
            "10 / (2 + 3), 2.0",
            "4 * 3 / 2, 6.0",
            "1 + 2 + 3 + 4, 10.0"
    })
    void validExpressions_ShouldCalculateCorrectly(String expression, double expected) {
        ExpressionCalculator calculator = new ExpressionCalculator(expression);
        double result = calculator.calculate();

        assertEquals(expected, result, 0.001,
                "Выражение: " + expression + " должно равняться " + expected);
    }

    @Test
    @DisplayName("Деление на ноль должно бросать исключение")
    void divisionByZero_ShouldThrowException() {
        ExpressionCalculator calculator = new ExpressionCalculator("10 / 0");
        ExpressionException exception = assertThrows(ExpressionException.class, calculator::calculate);

        assertTrue(exception.getMessage().contains("Деление на ноль"));
    }

    @Test
    @DisplayName("Выражение с некорректными символами должно бросать исключение")
    void expressionWithInvalidCharacters_ShouldThrowException() {
        ExpressionCalculator calculator = new ExpressionCalculator("2 @ 3");
        ExpressionException exception = assertThrows(ExpressionException.class, calculator::calculate);

        assertTrue(exception.getMessage().contains("Неожиданный символ"));
    }

    @Test
    @DisplayName("Незакрытая скобка должна бросать исключение")
    void unclosedParenthesis_ShouldThrowException() {
        ExpressionCalculator calculator = new ExpressionCalculator("(2 + 3");
        ExpressionException exception = assertThrows(ExpressionException.class, calculator::calculate);

        assertTrue(exception.getMessage().contains("Ожидается закрывающая скобка"));
    }

    @Test
    @DisplayName("Лишние символы в конце выражения должны бросать исключение")
    void extraCharactersAtEnd_ShouldThrowException() {
        ExpressionCalculator calculator = new ExpressionCalculator("2 + 3 abc");
        ExpressionException exception = assertThrows(ExpressionException.class, calculator::calculate);

        assertTrue(exception.getMessage().contains("Неожиданный символ"));
    }

    @ParameterizedTest
    @DisplayName("Выражения с пробелами должны обрабатываться корректно")
    @CsvSource({
            "  2 + 3  , 5.0",
            "2   +   3, 5.0",
            "( 2 + 3 ) * 4 , 20.0",
            " 10  /  2 , 5.0"
    })
    void expressionsWithSpaces_ShouldCalculateCorrectly(String expression, double expected) {
        ExpressionCalculator calculator = new ExpressionCalculator(expression);
        double result = calculator.calculate();

        assertEquals(expected, result, 0.001,
                "Выражение с пробелами: " + expression + " должно равняться " + expected);
    }
}