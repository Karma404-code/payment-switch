package com.mnps.payment.qr.control;

import com.mnps.payment.qr.entity.QrPayload;
import com.mnps.payment.shared.exception.BadRequestException;
import com.mnps.payment.transfer.boundary.TransferFacade;
import com.mnps.payment.transfer.control.TransferOutcome;
import com.mnps.payment.transfer.entity.TransferRequest;

public interface QrPaymentProcessor {
    static TransferOutcome initiate(QrPayload payload, TransferFacade transferFacade, String payerAccountId) {
        // Basic validation – extend with real checks later
        if (payload.gatewayTransactionId() == null || payload.gatewayTransactionId().isBlank()) {
            throw new BadRequestException("gatewayTransactionId is missing");
        }
        if (payload.merchant() == null) {
            throw new BadRequestException("merchant information is missing");
        }

        var transferRequest = new TransferRequest(
                payerAccountId,  // payer's account (from auth context)
                payload.merchant().id(),
                payload.transaction().amount(),
                payload.transaction().currencyCode(),
                payload.gatewayTransactionId());

        return transferFacade.transfer(transferRequest);
    }

    /*private static QrPaymentOutcome mapToQrOutcome(TransferOutcome outcome, QrPayload payload) {
        return switch (outcome) {
            case TransferOutcome.Success s -> new QrPaymentOutcome.Success(payload, s.transactionId());
            case TransferOutcome.AccountNotFound anf -> new QrPaymentOutcome.InvalidPayload("Account not found: " + anf.accountId());
            case TransferOutcome.InsufficientFunds isf -> new QrPaymentOutcome.InsufficientFunds(isf.sourceId());
        };
    }*/
}
