package org.example.task4.validator;

import org.example.task4.dto.Order;

import java.time.LocalDate;

public class DateValidator extends AbstractOrderValidator {

    @Override
    protected boolean additionalValidations(Order order) {
        return LocalDate.now().isAfter(order.getDate());
    }
}
