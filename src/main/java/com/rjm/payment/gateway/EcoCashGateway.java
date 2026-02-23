package com.rjm.payment.gateway;

import com.rjm.payment.dto.PaymentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EcoCashGateway implements PaymentGateway {

    @Override
    public String getName() {
        return "ECOCASH";
    }

    @Override
    public void process(PaymentRequest request) {
        log.info("Processing EcoCash payment for Merchant: {} | Amount: {} | Source: {}",
                request.getMerchantId(), request.getAmount(), request.getTransactionSource());

        // Mock API call to EcoCash
        log.info("Sending USSD push to {}", request.getRecipientPhone());
    }
}
