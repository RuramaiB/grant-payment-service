package com.rjm.payment.service;

import com.rjm.payment.dto.PaymentRequest;
import com.rjm.payment.gateway.PaymentGateway;
import com.rjm.payment.model.AuditTrail;
import com.rjm.payment.model.PaymentTransaction;
import com.rjm.payment.model.TransactionStatus;
import com.rjm.payment.repository.AuditTrailRepository;
import com.rjm.payment.repository.PaymentTransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentManager {

    private final List<PaymentGateway> gateways;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final PaymentTransactionRepository transactionRepository;
    private final AuditTrailRepository auditRepository;

    @Transactional
    public void initiatePayment(PaymentRequest request) {
        log.info("Initiating payment: {} | RequestId: {} | At: {}",
                request.getOrderId(), request.getRequestId(), OffsetDateTime.now());

        // Save Transaction
        PaymentTransaction transaction = PaymentTransaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .orderId(request.getOrderId())
                .gateway(request.getGateway())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .narration(request.getNarration())
                .customerPhone(request.getRecipientPhone())
                .status(TransactionStatus.INITIATED)
                .build();
        transactionRepository.save(transaction);

        // Save Audit
        auditRepository.save(AuditTrail.builder()
                .action("INITIATE_PAYMENT")
                .actor("SYSTEM_USER") // TODO: Extract from Glenda Token
                .status("SUCCESS")
                .details("Payment initiated for order: " + request.getOrderId() + " | Narration: "
                        + request.getNarration())
                .build());

        PaymentGateway gateway = gateways.stream()
                .filter(g -> g.getName().equalsIgnoreCase(request.getGateway()))
                .findFirst()
                .orElseThrow(() -> {
                    transaction.setStatus(TransactionStatus.FAILED);
                    transaction.setResponseMessage("Unsupported gateway");
                    transactionRepository.save(transaction);
                    return new RuntimeException("Unsupported gateway: " + request.getGateway());
                });

        try {
            gateway.process(request);
            transaction.setStatus(TransactionStatus.COMPLETED); // Mocking immediate completion for now
            transactionRepository.save(transaction);

            // Send Notification Event
            java.util.Map<String, Object> notification = new java.util.HashMap<>();
            notification.put("recipient", request.getRecipientPhone());
            notification.put("message", "Payment of " + request.getAmount() + " " + request.getCurrency()
                    + " successful. Order: " + request.getOrderId());
            notification.put("sourceSystem", "GRANT-PAYMENT-SERVICE");

            kafkaTemplate.send("notification.sms.requests", notification);
            log.info("Success notification sent to Kafka for order: {}", request.getOrderId());

        } catch (Exception e) {
            transaction.setStatus(TransactionStatus.FAILED);
            transaction.setResponseMessage(e.getMessage());
            transactionRepository.save(transaction);
            throw e;
        }

        // Emit status event
        kafkaTemplate.send("payment.initiated", request);
    }

    @KafkaListener(topics = "payment.requests", groupId = "payment-group")
    public void listen(PaymentRequest request) {
        log.info("Received Kafka payment request for order: {}", request.getOrderId());
        initiatePayment(request);
    }
}
