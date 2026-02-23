package com.rjm.payment.repository;

import com.rjm.payment.model.RefundAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RefundAuditRepository extends JpaRepository<RefundAudit, Long> {
    List<RefundAudit> findByBatchId(String batchId);

    List<RefundAudit> findByOriginalTransactionId(String originalTransactionId);

    java.util.Optional<com.rjm.payment.model.RefundAudit> findByRefundTransactionId(String refundTransactionId);
}
