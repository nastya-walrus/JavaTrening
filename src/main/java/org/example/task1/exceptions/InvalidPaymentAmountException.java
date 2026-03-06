package org.example.task1.exceptions;

public class InvalidPaymentAmountException extends PaymentValidationException {
    public InvalidPaymentAmountException(String message) {
        super(message);
    }
}
