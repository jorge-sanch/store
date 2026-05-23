package com.codewithmosh.store;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class OrederService {

    private PaymentServices paymentServices;

//    public OrederService(PaymentServices paymentServices){
//        this.paymentServices = paymentServices;
//    }

    public void placeOrder() {
        paymentServices.placeOrder(10);
    }

    public void setPaymentServices(PaymentServices paymentServices) {
        this.paymentServices = paymentServices;
    }
}
