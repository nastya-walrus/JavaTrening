package org.example.task1.service;

import org.example.task1.dto.PaymentProcessingStatistics;
import org.example.task1.payment.AbstractPayment;

import java.util.Arrays;

public class PaymentProcessor {

    private final PaymentProcessingStatistics statistics = new PaymentProcessingStatistics();

    public void process(AbstractPayment[] payments) {
        Arrays.stream(payments)
                .forEach(this::process);
    }

    private void process(AbstractPayment payment) {

        try {
            payment.process(payment.getAmount());
        } catch (Exception e) {
            statistics.registerFailedPayment(payment);
        }

        statistics.addPaymentStatistics(payment.getPaymentType(), payment.getAmount());
    }
}
