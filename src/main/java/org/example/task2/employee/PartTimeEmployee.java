package org.example.task2.employee;

import java.math.BigDecimal;

public class PartTimeEmployee extends AbstractEmployee {

    @Override
    public BigDecimal calculateSalary() {

        BigDecimal salary = BigDecimal.valueOf(50000);
        validateSalary(salary);

        return salary;
    }

    @Override
    public String getType() {
        return "PART_TIME";
    }
}
