package org.example.task3.product;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.StringJoiner;

public class Electronics extends AbstractProduct {

    public Electronics(int id,
                       BigDecimal price,
                       String name) {
        super(id, price, name);

    }

    @Override
    public boolean isExpired() {
        return false;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Electronics.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("name='" + name + "'")
                .add("price=" + price)
                .toString();
    }
}
