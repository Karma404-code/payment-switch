package com.mnps.payment.qr.control;

import com.mnps.payment.qr.entity.QrPayload;

public interface QrPaymentProcessor {

    static QrPaymentOutcome initiate(QrPayload payload) {
                // Basic validation – extend with real checks later
        if (payload.gatewayTransactionId() == null || payload.gatewayTransactionId().isBlank()) {
            return new QrPaymentOutcome.InvalidPayload("gatewayTransactionId is missing");
        }
        if (payload.merchant() == null) {
            return new QrPaymentOutcome.InvalidPayload("merchant information is missing");
        }
        // Simulate a success for now (no real settlement yet)
        return new QrPaymentOutcome.Success(payload, "TXN-" + System.currentTimeMillis());

    }
}
