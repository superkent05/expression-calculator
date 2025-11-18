package com.calculator;

/**
 * Исключение, выбрасываемое при ошибках в математическом выражении
 */
public class ExpressionException extends RuntimeException {

    /**
     * Конструктор с сообщением об ошибке
     *
     * @param message сообщение об ошибке
     */
    public ExpressionException(String message) {
        super(message);
    }

    /**
     * Конструктор с сообщением и причиной
     *
     * @param message сообщение об ошибке
     * @param cause причина исключения
     */
    public ExpressionException(String message, Throwable cause) {
        super(message, cause);
    }
}