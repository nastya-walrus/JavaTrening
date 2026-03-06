package org.example.task3.exceptions;

public class InvalidPriceException extends ProductException {
    public InvalidPriceException() {
        super("Price must be positive");
    }
}
