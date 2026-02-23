package com.rjm.payment.gateway;

import com.rjm.payment.dto.PaymentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class BankGateway implements PaymentGateway {

    @Override
    public String getName() {
        return "BANK";
    }

    @Override
    public void process(PaymentRequest request) {
        String bankName = request.getMetadata() != null ? request.getMetadata().getOrDefault("bankName", "Generic Bank")
                : "Generic Bank";

        log.info("Processing Bank Integration for: {} | Amount: {} {}",
                bankName, request.getAmount(), request.getCurrency());

        // Mock Bank API Integration (ISO8583 or REST)
        log.info("Bank transaction instruction sent for order: {}", request.getOrderId());
    }
}
