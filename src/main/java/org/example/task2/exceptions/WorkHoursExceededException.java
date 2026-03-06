package org.example.task2.exceptions;

public class WorkHoursExceededException extends PayrollException {
    public WorkHoursExceededException(String message) {
        super(message);
    }
}
