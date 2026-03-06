package org.example.task2.service;

import org.example.task2.employee.Employee;
import org.example.task2.exceptions.PayrollException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class PayrollService {

    public Map<String, BigDecimal> calculatePayroll(List<Employee> employees,
                                                    List<Employee> problematicEmployees) {

        return employees.stream()
                .map(emp -> processEmployee(emp, problematicEmployees))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(
                                Map.Entry::getValue,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                        )
                ));
    }

    private Optional<Map.Entry<String, BigDecimal>> processEmployee(
            Employee employee,
            List<Employee> problematicEmployees) {

        try {

            BigDecimal salary = employee.calculateSalary();

            return Optional.of(
                    Map.entry(employee.getType(), salary)
            );

        } catch (PayrollException e) {

            problematicEmployees.add(employee);

            return Optional.empty();
        }
    }
}
