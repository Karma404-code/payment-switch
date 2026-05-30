package com.mnps.payment.card.boundary;

import com.mnps.payment.card.control.CardPaymentProcessor;
import com.mnps.payment.card.entity.CardTransactionRequest;
import com.mnps.payment.transfer.control.TransferOutcome;
import jakarta.json.JsonObject;
import org.springframework.stereotype.Service;

@Service
public class CardPaymentFacade {

    public JsonObject process(JsonObject requestBody) {
        var request = CardTransactionRequest.fromJson(requestBody);

        var output = CardPaymentProcessor.initiate(request);
        return switch (output) {
            case TransferOutcome.Success s -> succussToJson(s);
            case TransferOutcome.InsufficientFunds isf -> errorToJson(isf);
            case TransferOutcome.AccountNotFound anf -> errorToJson(anf);
        };
    }

    private JsonObject errorToJson(TransferOutcome error) {
        return null;
    }

    private JsonObject succussToJson(TransferOutcome success) {
        return null;
    }
}
