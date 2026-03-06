package org.example.task1.dto;

import org.example.task1.payment.PaymentMethod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentProcessingStatistics {

    private final Map<String, Double> statistics = new HashMap<>();
    private final List<PaymentMethod> failedPayments = new ArrayList<>();

    public void addPaymentStatistics(String paymentType, double amount) {
        statistics.put(paymentType, statistics.getOrDefault(paymentType, 0.) + amount);
    }

    public void registerFailedPayment(PaymentMethod paymentMethod) {
        failedPayments.add(paymentMethod);
    }

    public Map<String, Double> getStatistics() {
        return statistics;
    }

    public List<PaymentMethod> getFailedPayments() {
        return failedPayments;
    }

}
