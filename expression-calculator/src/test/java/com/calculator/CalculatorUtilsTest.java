package com.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование утилит калькулятора")
class CalculatorUtilsTest {

    @ParameterizedTest
    @DisplayName("Проверка корректности скобок")
    @CsvSource({
            "(2 + 3), true",
            "((2 + 3) * 4), true",
            "2 + 3, true",
            "(2 + 3 * 4), true",
            "((2 + 3)), true",
            "(), true",
            "((2 + 3), false",
            "2 + 3), false",
            ")(, false",
            "())), false",
            "(((), false"
    })
    void hasValidParentheses_ShouldReturnCorrectResult(String expression, boolean expected) {
        boolean result = CalculatorUtils.hasValidParentheses(expression);
        assertEquals(expected, result,
                "Выражение: " + expression + " должно иметь корректные скобки: " + expected);
    }

    @ParameterizedTest
    @DisplayName("Проверка допустимых символов")
    @CsvSource({
            "2 + 3, true",
            "10 - 4 * 2, true",
            "2.5 / 1.5, true",
            "2 ^ 3, true",
            "(2 + 3), true",
            "2 + 3 - 4 * 5 / 6 ^ 7, true",
            "2 @ 3, false",
            "abc, false",
            "2 + three, false",
            "2 + 3!, false",
            "sqrt(4), false"
    })
    void containsOnlyValidCharacters_ShouldReturnCorrectResult(String expression, boolean expected) {
        boolean result = CalculatorUtils.containsOnlyValidCharacters(expression);
        assertEquals(expected, result,
                "Выражение: " + expression + " должно содержать только допустимые символы: " + expected);
    }

    @Test
    @DisplayName("Проверка null выражения для скобок")
    void hasValidParenthesesWithNull_ShouldReturnFalse() {
        assertFalse(CalculatorUtils.hasValidParentheses(null));
    }

    @Test
    @DisplayName("Проверка null выражения для символов")
    void containsOnlyValidCharactersWithNull_ShouldReturnFalse() {
        assertFalse(CalculatorUtils.containsOnlyValidCharacters(null));
    }

    @ParameterizedTest
    @DisplayName("Выражения с пробелами должны проходить проверку символов")
    @ValueSource(strings = {
            "2 + 3",
            " 10 - 4 ",
            "( 2 + 3 ) * 4",
            "2.5 * 3.14"
    })
    void expressionsWithSpaces_ShouldContainOnlyValidCharacters(String expression) {
        assertTrue(CalculatorUtils.containsOnlyValidCharacters(expression),
                "Выражение с пробелами должно содержать только допустимые символы: " + expression);
    }

    @ParameterizedTest
    @DisplayName("Сложные выражения с пробелами должны иметь корректные скобки")
    @CsvSource({
            "( (2 + 3) * (4 - 1) ), true",
            "( 2 + ( 3 * ( 4 - 1 ) ) ), true",
            "( ( 2 + 3 ) * 4, false",
            "2 + 3 ) * 4, false"
    })
    void complexExpressionsWithSpaces_ShouldHaveValidParentheses(String expression, boolean expected) {
        boolean result = CalculatorUtils.hasValidParentheses(expression);
        assertEquals(expected, result,
                "Сложное выражение с пробелами: " + expression + " должно иметь корректные скобки: " + expected);
    }
}