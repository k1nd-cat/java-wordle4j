package ru.yandex.practicum.exception.game;

public class WordNotFoundException extends WordleGameException {

    public WordNotFoundException(String message) {
        super(message);
    }

    public WordNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
