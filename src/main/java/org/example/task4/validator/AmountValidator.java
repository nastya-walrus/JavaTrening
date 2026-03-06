package org.example.task4.validator;

import org.example.task4.dto.Order;

public class AmountValidator extends AbstractOrderValidator {
    @Override
    protected boolean additionalValidations(Order order) {
        return order.getAmount() > 0;
    }
}
