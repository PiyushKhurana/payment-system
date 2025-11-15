package com.payments.cart;

import com.payments.strategy.PaymentStrategy;

public class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(int amount) {
        if (paymentStrategy == null) {
            System.out.println("Error: No payment method selected!");
            return;
        }
        paymentStrategy.pay(amount);
    }
}
