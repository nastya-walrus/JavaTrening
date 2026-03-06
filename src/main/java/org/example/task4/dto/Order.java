package org.example.task4.dto;

import java.time.LocalDate;
import java.util.StringJoiner;

public class Order {

    private final double amount;
    private final String status;
    private final LocalDate date;

    public Order(double amount, String status, LocalDate date) {
        this.amount = amount;
        this.status = status;
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Order.class.getSimpleName() + "[", "]")
                .add("amount=" + amount)
                .add("status='" + status + "'")
                .add("date=" + date)
                .toString();
    }
}
