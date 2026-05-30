package com.mnps.payment.card.control;

import com.mnps.payment.card.entity.CardTransactionRequest;
import com.mnps.payment.transfer.control.TransferOutcome;
import jakarta.json.JsonObject;

public interface CardPaymentProcessor {

    static TransferOutcome initiate(CardTransactionRequest request) {

        return new TransferOutcome.InsufficientFunds("acc-id");
    }
}
