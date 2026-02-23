package com.rjm.payment.gateway;

import com.rjm.payment.dto.PaymentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EcoCashUsdGateway implements PaymentGateway {

    @Value("${payment.ecocash.merchant-code}")
    private String merchantCode;

    @Override
    public String getName() {
        return "ECOCASH_USD";
    }

    @Override
    public void process(PaymentRequest request) {
        log.info("Processing EcoCash USD payment. Merchant: {} | Amount: USD {}",
                merchantCode, request.getAmount());

        // Mock EcoCash USD API call (USSD Push)
        log.info("Sending EcoCash USD Push to {}", request.getRecipientPhone());
    }
}
