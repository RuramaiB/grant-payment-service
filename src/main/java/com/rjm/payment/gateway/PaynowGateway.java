package com.rjm.payment.gateway;

import com.rjm.payment.dto.PaymentRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
public class PaynowGateway implements PaymentGateway {

    @Value("${payment.paynow.integration-id}")
    private String integrationId;

    @Value("${payment.paynow.integration-key}")
    private String integrationKey;

    @Override
    public String getName() {
        return "PAYNOW";
    }

    @Override
    public void process(PaymentRequest request) {
        log.info("Processing Paynow payment: ID: {} | Amount: {} {}",
                integrationId, request.getAmount(), request.getCurrency());

        // Mock Paynow Initiation (Normally uses Paynow SDK or REST API)
        // In a real implementation, we would send a POST to
        // https://www.paynow.co.zw/interface/initiatetransaction
        log.info("Paynow transaction initiated for order: {}", request.getOrderId());
    }
}
