package com.rjm.payment.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Map;

@Data
public class PaymentRequest {
    private String gateway; // ECOCASH, STRIPE
    private BigDecimal amount;
    private String currency;
    private String recipientPhone;
    private String orderId;
    private String narration;

    // Audit & Tracking
    private String merchantId;
    private String transactionSource; // Web, POS, Mobile
    private String requestId;
    private Map<String, String> metadata;
}
