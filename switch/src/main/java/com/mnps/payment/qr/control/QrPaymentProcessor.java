package com.mnps.payment.qr.control;

import com.mnps.payment.fraud.control.FraudAnalyzer;
import com.mnps.payment.fraud.control.FraudResult;
import com.mnps.payment.qr.entity.QrPayload;
import com.mnps.payment.shared.exception.control.BadRequestException;
import com.mnps.payment.shared.exception.control.FraudDetectedException;
import com.mnps.payment.transfer.boundary.TransferFacade;
import com.mnps.payment.transfer.control.TransferOutcome;
import com.mnps.payment.transfer.entity.TransferRequest;

import java.math.BigDecimal;

public interface QrPaymentProcessor {
    static TransferOutcome initiate(QrPayload payload,
                                    TransferFacade transferFacade,
                                    String customerId) {
        // Basic validation
        if (payload.merchantId() == null || payload.merchantId().isBlank()) {
            throw new BadRequestException("merchantId is missing");
        }
        if (payload.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("amount must be positive");
        }

        var transferRequest = new TransferRequest(
                customerId,  // payer's account (from auth context)
                payload.merchantId(),
                payload.amount(),
                payload.currencyCode(),
                "QR_PAYMENT");

        FraudResult fraudResult = FraudAnalyzer.evaluate(transferRequest);
        if (fraudResult instanceof FraudResult.Rejected(String reason)) {
            throw new FraudDetectedException(reason);
        }

        return transferFacade.transfer(transferRequest);
    }
}
