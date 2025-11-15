package com.payments.factory;

import com.payments.strategy.*;

public class PaymentFactory {

    public static PaymentStrategy getPaymentMethod(String type, String value) {
        return switch (type.toLowerCase()) {
            case "card" -> new CreditCardPayment(value);
            case "paypal" -> new PayPalPayment(value);
            case "upi" -> new UpiPayment(value);
            default -> throw new IllegalArgumentException("Invalid payment type");
        };
    }
}
