package com.learningspringboot.demo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

@Component
@ConditionalOnProperty(name="payment.provider",havingValue = "razorpay")
public class RazorPayService implements PaymentService{

    public String pay() {
        return "RazorPay Payment";
    }
}
