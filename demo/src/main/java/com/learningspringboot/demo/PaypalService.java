package com.learningspringboot.demo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="payment.provider",havingValue = "paypal")
public class PaypalService implements PaymentService{

    public String pay() {
        return "Paypal Payment";
    }
}
