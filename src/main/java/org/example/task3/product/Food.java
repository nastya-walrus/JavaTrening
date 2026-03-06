package org.example.task3.product;

import org.example.task3.exceptions.ExpiredProductException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.StringJoiner;

public class Food extends AbstractProduct {

    protected LocalDate bestBeforeDate;

    public Food(int id,
                LocalDate bestBeforeDate,
                BigDecimal price,
                String name) {
        super(id, price, name);
        this.bestBeforeDate = bestBeforeDate;
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(bestBeforeDate);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Food.class.getSimpleName() + "[", "]")
                .add("bestBeforeDate=" + bestBeforeDate)
                .add("id=" + id)
                .add("name='" + name + "'")
                .add("price=" + price)
                .toString();
    }
}
