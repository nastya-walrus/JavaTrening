package org.example.task2.employee;

import java.math.BigDecimal;

public class FullTimeEmployee extends AbstractEmployee {

    @Override
    public BigDecimal calculateSalary() {
        BigDecimal salary = tariff;
        validateSalary(salary);

        return salary;
    }

    @Override
    public String getType() {
        return "FULL_TIME";
    }
}
