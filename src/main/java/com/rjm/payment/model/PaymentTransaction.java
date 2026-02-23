package com.rjm.payment.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String transactionId; // Internal ID

    private String orderId;
    private String gateway; // PAYNOW, ECOCASH_USD, INNBUCKS
    private BigDecimal amount;
    private String currency; // ZWL, USD

    private String narration;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status; // INITIATED, PENDING, COMPLETED, FAILED, CANCELLED, REFUNDED

    private String customerEmail;
    private String customerPhone;

    private String vendorReference; // Reference from Paynow/EcoCash
    private String responseMessage;

    private String refundTransactionId; // Reference to the original transaction if this is a refund

    @Column(name = "created_at", updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
