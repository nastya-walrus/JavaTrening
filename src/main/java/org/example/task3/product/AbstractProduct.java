package org.example.task3.product;

import java.math.BigDecimal;

public abstract class AbstractProduct implements Product {

    protected int id;
    protected String name;
    protected BigDecimal price;

    public AbstractProduct(int id, BigDecimal price, String name) {
        this.id = id;
        this.price = price;
        this.name = name;
    }

    public boolean isValidPrice() {
        return price.compareTo(BigDecimal.ZERO) < 0;
    }


    @Override
    public BigDecimal getFinalPrice() {
        return price;
    }
}
