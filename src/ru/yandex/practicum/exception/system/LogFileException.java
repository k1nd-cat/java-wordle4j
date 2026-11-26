package ru.yandex.practicum.exception.system;

public class LogFileException extends WordleSystemException {

    public LogFileException(String message) {
        super(message);
    }

    public LogFileException(String message, Throwable cause) {
        super(message, cause);
    }
}
