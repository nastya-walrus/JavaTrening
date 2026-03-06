package org.example.task1.payment;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.task1.exceptions.InvalidPaymentAmountException;

public abstract class AbstractPayment implements PaymentMethod {

    protected final Logger logger = LogManager.getLogger();

    private final double amount;

    protected AbstractPayment(double amount) {
        this.amount = amount;
    }

    @Override
    public final void process(double amount) {
        logger.info("Processing {}", amount);
        validateAmount(amount);
        processSpecific(amount);
    }

    private static void validateAmount(double amount) {
        if (amount < 0) {
            throw new InvalidPaymentAmountException(
                    "Incorrect amount provided: " + amount
            );
        }
    }

    protected abstract void processSpecific(double amount);

    public double getAmount() {
        return amount;
    }

    public abstract String getPaymentType();

}
