package com.rjm.payment.gateway;

import com.rjm.payment.dto.PaymentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class InnbucksGateway implements PaymentGateway {

    @Value("${payment.innbucks.api-url}")
    private String apiUrl;

    @Override
    public String getName() {
        return "INNBUCKS";
    }

    @Override
    public void process(PaymentRequest request) {
        log.info("Processing Innbucks payment via API: {} | Amount: USD {}",
                apiUrl, request.getAmount());

        // Mock Innbucks API call
        log.info("Initiating Innbucks request for phone: {}", request.getRecipientPhone());
    }
}
