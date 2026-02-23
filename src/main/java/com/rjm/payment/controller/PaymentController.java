package com.rjm.payment.controller;

import com.rjm.payment.dto.PaymentRequest;
import com.rjm.payment.service.PaymentManager;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentManager paymentManager;

    @PostMapping("/initiate")
    public ResponseEntity<Void> initiate(@RequestBody PaymentRequest request) {
        paymentManager.initiatePayment(request);
        return ResponseEntity.ok().build();
    }
}
