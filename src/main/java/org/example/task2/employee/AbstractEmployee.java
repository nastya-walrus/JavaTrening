package org.example.task2.employee;

import org.example.task2.exceptions.InvalidSalaryException;

import java.math.BigDecimal;

public abstract class AbstractEmployee implements Employee {

    public static final BigDecimal tariff = new BigDecimal("100_000");

    protected void validateSalary(BigDecimal salary) {
        if (salary == null || salary.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidSalaryException("Salary must be positive");
        }
    }
}
