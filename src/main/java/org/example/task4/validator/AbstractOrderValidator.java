package org.example.task4.validator;

import org.example.task4.dto.Order;

public abstract class AbstractOrderValidator implements OrderValidator {

    @Override
    public final boolean validate(Order order) {
        return order != null && additionalValidations(order);
    }

    protected boolean additionalValidations(Order order){
        return true;
    };
}
