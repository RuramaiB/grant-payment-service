package com.rjm.payment.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "refund_audit")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RefundAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalTransactionId;
    private String refundTransactionId;
    private BigDecimal amount;
    private String reason;
    private String status; // REQUESTED, PROCESSED, FAILED

    private String narration;

    private boolean isBulk;
    private String batchId;

    @CreationTimestamp
    private LocalDateTime timestamp;
}
