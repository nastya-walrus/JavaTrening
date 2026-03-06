package org.example.task2.employee;

import java.math.BigDecimal;

public class ContractEmployee extends AbstractEmployee {

    @Override
    public BigDecimal calculateSalary() {

        BigDecimal salary = BigDecimal.valueOf(300000);
        validateSalary(salary);

        return salary;
    }

    @Override
    public String getType() {
        return "CONTRACT";
    }
}
