package dev.honcharov.shipment.exception;

public class CannotUpdateException extends RuntimeException {
    public CannotUpdateException(String message) {
        super(message);
    }
}
