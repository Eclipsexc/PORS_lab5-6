package dev.honcharov.tracking.exception;

public class CannotUpdateException extends RuntimeException {
    public CannotUpdateException(String message) {
        super(message);
    }
}
