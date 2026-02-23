package com.rjm.payment.gateway;

import com.rjm.payment.dto.PaymentRequest;

public interface PaymentGateway {
    String getName();

    void process(PaymentRequest request);
}
