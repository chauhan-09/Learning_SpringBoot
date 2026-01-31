package com.learningspringboot.demo;

import org.springframework.stereotype.Component;

@Component
public class RazorPayService {

    public String pay() {

        return "RazorPay Payment";
    }
}
