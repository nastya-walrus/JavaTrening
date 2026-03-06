package org.example.task4.validator;

import org.example.task4.dto.Order;

import java.util.Set;

public class StatusValidator extends AbstractOrderValidator {

    public static final Set<String> VALID_STATUSES =
            Set.of(
              "NEW", "DELIVERED", "CANCELED"
            );

    @Override
    protected boolean additionalValidations(Order order) {
        return VALID_STATUSES.contains(order.getStatus());
    }
}
