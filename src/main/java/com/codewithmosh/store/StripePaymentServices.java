package com.codewithmosh.store;

public class StripePaymentServices implements PaymentServices {
    @Override
    public void  placeOrder(Integer amount) {
        System.out.println("Stripe Payment");
        System.out.println("Amounth: " + amount);
    }
}
