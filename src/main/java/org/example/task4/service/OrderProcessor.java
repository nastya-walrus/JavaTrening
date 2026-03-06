package org.example.task4.service;

import org.example.task1.payment.AbstractPayment;
import org.example.task4.dto.Order;
import org.example.task4.dto.OrderStatistic;
import org.example.task4.exceptions.OrderValidationException;
import org.example.task4.validator.AbstractOrderValidator;
import org.example.task4.validator.AmountValidator;
import org.example.task4.validator.DateValidator;
import org.example.task4.validator.OrderValidator;
import org.example.task4.validator.StatusValidator;

import java.util.Arrays;
import java.util.List;

public class OrderProcessor {

    private final List<OrderValidator> validators = List.of(
            new AmountValidator(),
            new DateValidator(),
            new StatusValidator()
    );

    public void validate(Order[] orders) {
        boolean isValid =  Arrays.stream(orders)
                .allMatch(order->validators
                        .stream()
                        .allMatch(validator->validator.validate(order)));
        if (!isValid) {
            throw new OrderValidationException("Invalid order");
        }
    }


}
