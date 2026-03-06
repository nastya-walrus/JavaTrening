package org.example.task3.exceptions;

public class ExpiredProductException extends ProductException {
    public ExpiredProductException(String message) {
        super(message);
    }
}
