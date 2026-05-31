package com.mnps.payment.qr.boundary;

import com.mnps.payment.qr.control.QrPaymentProcessor;
import com.mnps.payment.qr.entity.QrPayload;
import com.mnps.payment.transfer.boundary.TransferFacade;
import com.mnps.payment.transfer.control.TransferOutcome;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QrPaymentFacade {

    @Autowired TransferFacade transferFacade;

    String payerAccountId = "Payer-001"; // get from e-gateway

    public JsonObject process(JsonObject requestJson) {
        QrPayload qrPayload = QrPayload.fromJson(requestJson);
        TransferOutcome outcome = QrPaymentProcessor.initiate(qrPayload, transferFacade, payerAccountId);

        return switch (outcome) {
            case TransferOutcome.Success success -> successToJson(success, qrPayload);
            case TransferOutcome.AccountNotFound anf -> errorToJson("Account not found: " + anf.accountId());
            case TransferOutcome.InsufficientFunds isf -> errorToJson("Insufficient Funds: " + isf.sourceId());
            case TransferOutcome.IssuerDeclined id -> errorToJson("Issuer Declined: " + id.sourceId());
        };
    }

    JsonObject successToJson(TransferOutcome.Success success, QrPayload qrPayload) {
        return Json.createObjectBuilder()
                .add("transactionId", success.transactionId())
                .add("qrPayload", qrPayload.toJson())
                .build();
    }
    JsonObject errorToJson(String reason) {
        return Json.createObjectBuilder()
                .add("error", reason)
                .build();
    }
}
