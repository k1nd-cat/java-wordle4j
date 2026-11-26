package ru.yandex.practicum.exception.internal;

public class WordleInternalException extends RuntimeException {

    public WordleInternalException(String message) {
        super(message);
    }

    public WordleInternalException(String message, Throwable cause) {
        super(message, cause);
    }
}
