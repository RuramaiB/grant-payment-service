package com.rjm.payment.controller;

import com.rjm.payment.service.RefundService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payments/refunds")
@RequiredArgsConstructor
public class RefundController {

    private final RefundService refundService;

    @PostMapping("/{transactionId}")
    public ResponseEntity<Map<String, String>> refund(@PathVariable String transactionId,
            @RequestBody Map<String, String> body) {
        String reason = body.getOrDefault("reason", "No reason provided");
        String refundId = refundService.initiateRefund(transactionId, reason);
        return ResponseEntity.ok(Map.of("status", "SUCCESS", "refundId", refundId));
    }
}
