package org.example.task1.enums;

public enum PaymentType {
    CARD_PAYMENT("CardPayment"),
    CRYPTO_PAYMENT("CryptoPayment"),
    PAYPAL_PAYMENT("PaypalPayment");

    private final String alias;

    PaymentType(String alias) {
        this.alias = alias;
    }
    public String getAlias() {return this.alias;}
}
