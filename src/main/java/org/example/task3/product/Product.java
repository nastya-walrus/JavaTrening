package org.example.task3.product;

import java.math.BigDecimal;

public interface Product {
    BigDecimal getFinalPrice();

    boolean isExpired();

    boolean isValidPrice();
}
