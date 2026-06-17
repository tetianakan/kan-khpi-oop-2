package ua.khpi.oop.lab08.exception;

public class InvalidProjectItemException extends Exception {
    public InvalidProjectItemException(String message) {
        super(message);
    }

    public InvalidProjectItemException(String message, Throwable cause) {
        super(message, cause);
    }
}
