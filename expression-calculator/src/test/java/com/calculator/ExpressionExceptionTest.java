package com.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование исключения ExpressionException")
class ExpressionExceptionTest {

    @Test
    @DisplayName("Создание исключения с сообщением")
    void exceptionWithMessage_ShouldContainMessage() {
        String errorMessage = "Тестовое сообщение об ошибке";
        ExpressionException exception = new ExpressionException(errorMessage);

        assertEquals(errorMessage, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    @DisplayName("Создание исключения с сообщением и причиной")
    void exceptionWithMessageAndCause_ShouldContainBoth() {
        String errorMessage = "Тестовое сообщение об ошибке";
        Throwable cause = new IllegalArgumentException("Причина ошибки");
        ExpressionException exception = new ExpressionException(errorMessage, cause);

        assertEquals(errorMessage, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    @DisplayName("Исключение должно быть типа RuntimeException")
    void exception_ShouldBeRuntimeException() {
        ExpressionException exception = new ExpressionException("Ошибка");

        assertTrue(exception instanceof RuntimeException,
                "ExpressionException должен быть подклассом RuntimeException");
    }
}