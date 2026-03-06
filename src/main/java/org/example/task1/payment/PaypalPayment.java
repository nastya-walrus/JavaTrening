package org.example.task1.payment;

import static org.example.task1.enums.PaymentType.PAYPAL_PAYMENT;

public class PaypalPayment extends AbstractPayment {

    public PaypalPayment(double amount) {
        super(amount);
    }

    @Override
    public void processSpecific(double amount) {
        logger.info("Paypal Payment Process");
    }

    @Override
    public String getPaymentType() {
        return PAYPAL_PAYMENT.getAlias();
    }
}
