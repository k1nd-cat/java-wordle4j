package ru.yandex.practicum.exception.game;

public abstract class WordleGameException extends Exception {

    public WordleGameException(String message) {
        super(message);
    }

    public WordleGameException(String message, Throwable cause) {
        super(message, cause);
    }
}
