package com.tekpyramid.tourmanagementcrud.payment.factory;

import com.tekpyramid.tourmanagementcrud.payment.processor.PaymentProcessor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentFactory {

    private final Map<String, PaymentProcessor> processorMap;

    public PaymentFactory(Map<String, PaymentProcessor> processorMap) {
        this.processorMap = processorMap;
    }

    public PaymentProcessor getProcessor(String paymentMethod) {

        PaymentProcessor processor = processorMap.get(paymentMethod.toUpperCase());

        if (processor == null) {
            throw new RuntimeException("Invalid payment method");
        }

        return processor;
    }
}