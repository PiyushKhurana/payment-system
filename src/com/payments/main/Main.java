package com.payments.main;

import com.payments.cart.ShoppingCart;
import com.payments.factory.PaymentFactory;
import com.payments.strategy.PaymentStrategy;

public class Main {
    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

        PaymentStrategy method1 =
                PaymentFactory.getPaymentMethod("card", "1234-5678-9012");

        cart.setPaymentStrategy(method1);
        cart.checkout(500);

        PaymentStrategy method2 =
                PaymentFactory.getPaymentMethod("paypal", "user@example.com");

        cart.setPaymentStrategy(method2);
        cart.checkout(1200);
    }
}
