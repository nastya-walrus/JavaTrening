package org.example.task3.product;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.StringJoiner;

public class Book extends AbstractProduct {

    public Book(int id,
                BigDecimal price,
                String name) {
        super(id,  price, name);
    }

    @Override
    public boolean isExpired() {
        return false;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Book.class.getSimpleName() + "[", "]")
                .add("price=" + price)
                .add("name='" + name + "'")
                .add("id=" + id)
                .toString();
    }
}
