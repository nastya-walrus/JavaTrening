package org.example.task1.payment;

import static org.example.task1.enums.PaymentType.CRYPTO_PAYMENT;

public class CryptoPayment extends AbstractPayment {

    public CryptoPayment(double amount) {
        super(amount);
    }

    @Override
    public void processSpecific(double amount) {
        logger.info("Crypto Payment Process");
    }

    @Override
    public String getPaymentType() {
        return CRYPTO_PAYMENT.getAlias();
    }
}
