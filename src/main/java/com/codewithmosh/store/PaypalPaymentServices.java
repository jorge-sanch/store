package com.codewithmosh.store;

import org.springframework.stereotype.Service;

@Service
public class PaypalPaymentServices implements PaymentServices {

    @Override
    public void placeOrder(Integer amount) {
        System.out.println("Paypal Payment");
        System.out.println("Amounth: " + amount);
    }
}
