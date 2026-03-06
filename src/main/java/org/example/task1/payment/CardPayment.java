package org.example.task1.payment;

import static org.example.task1.enums.PaymentType.CARD_PAYMENT;

public class CardPayment extends AbstractPayment {

    public CardPayment(double amount) {
        super(amount);
    }

    @Override
    public void processSpecific(double amount) {
        logger.info("Card Payment Process");
    }

    @Override
    public String getPaymentType() {
        return CARD_PAYMENT.getAlias();
    }
}
