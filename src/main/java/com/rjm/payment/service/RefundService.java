package com.rjm.payment.service;

import com.rjm.payment.model.PaymentTransaction;
import com.rjm.payment.model.RefundAudit;
import com.rjm.payment.model.TransactionStatus;
import com.rjm.payment.repository.PaymentTransactionRepository;
import com.rjm.payment.repository.RefundAuditRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class RefundService {

    private final PaymentTransactionRepository transactionRepository;
    private final RefundAuditRepository refundAuditRepository;

    @Transactional
    public String initiateRefund(String transactionId, String reason) {
        log.info("Initiating refund for transaction: {}", transactionId);

        PaymentTransaction originalTx = transactionRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Original transaction not found: " + transactionId));

        if (originalTx.getStatus() != TransactionStatus.COMPLETED) {
            throw new RuntimeException(
                    "Only completed transactions can be refunded. Current status: " + originalTx.getStatus());
        }

        String refundId = UUID.randomUUID().toString();

        // Update original transaction
        originalTx.setStatus(TransactionStatus.REFUNDED);
        originalTx.setRefundTransactionId(refundId);
        transactionRepository.save(originalTx);

        // Record refund audit
        RefundAudit audit = RefundAudit.builder()
                .originalTransactionId(transactionId)
                .refundTransactionId(refundId)
                .amount(originalTx.getAmount())
                .reason(reason)
                .status("PROCESSED")
                .narration("Refund for " + originalTx.getNarration())
                .build();
        refundAuditRepository.save(audit);

        log.info("Refund processed successfully. RefundId: {}", refundId);
        return refundId;
    }

    @Transactional
    public void bulkRefund(java.util.List<String> transactionIds, String batchId, String reason) {
        log.info("Processing bulk refund for batch: {} | Count: {}", batchId, transactionIds.size());
        for (String id : transactionIds) {
            try {
                String refundId = initiateRefund(id, reason);
                // Update specific audit for bulk
                refundAuditRepository.findByRefundTransactionId(refundId).ifPresent(audit -> {
                    audit.setBulk(true);
                    audit.setBatchId(batchId);
                    refundAuditRepository.save(audit);
                });
            } catch (Exception e) {
                log.error("Failed to refund transaction {} in batch {}: {}", id, batchId, e.getMessage());
            }
        }
    }
}
