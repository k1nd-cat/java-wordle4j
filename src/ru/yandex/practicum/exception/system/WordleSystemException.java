package ru.yandex.practicum.exception.system;

public abstract class WordleSystemException extends RuntimeException {

    public WordleSystemException(String message) {
        super(message);
    }

    public WordleSystemException(String message, Throwable cause) {
        super(message, cause);
    }
}
