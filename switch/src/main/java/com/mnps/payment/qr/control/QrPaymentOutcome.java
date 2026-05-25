package com.mnps.payment.qr.control;

import com.mnps.payment.qr.entity.QrPayload;

public sealed interface QrPaymentOutcome permits
        QrPaymentOutcome.Success,
        QrPaymentOutcome.InvalidPayload,
        QrPaymentOutcome.InsufficientFunds {
    record Success(QrPayload qrPayload, String transactionId) implements QrPaymentOutcome {}
    record InvalidPayload(String reason) implements QrPaymentOutcome {}
    record InsufficientFunds(String accountId) implements QrPaymentOutcome {}
}
