package com.mnps.payment.transfer.boundary;

import com.mnps.payment.transfer.control.TransferOutcome;
import com.mnps.payment.transfer.control.TransferProcessor;
import com.mnps.payment.transfer.entity.Account;
import com.mnps.payment.transfer.entity.TransferRequest;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class TransferFacade {

    final ConcurrentHashMap<String, Account> accounts = new ConcurrentHashMap<>();
    JsonObject transfer(JsonObject jsonBody) {
        var request = TransferRequest.fromJson(jsonBody);
        var outcome = TransferProcessor.process(request, accounts);

        return switch (outcome) {
            case TransferOutcome.Success success -> successToJson(success);
            case TransferOutcome.AccountNotFound _ -> errorToJson("Account Not Found");
            case TransferOutcome.InsufficientFunds _ -> errorToJson("Insufficient Funds");
        };
    }

    private JsonObject errorToJson(String message) {
        return Json.createObjectBuilder()
                .add("error", message)
                .build();
    }

    JsonObject successToJson(TransferOutcome.Success transferOutcome) {
        return Json.createObjectBuilder()
                .add("transactionId", transferOutcome.transactionId())
                .add("sourceBalance", transferOutcome.updatedSource().balance())
                .add("destinationBalance", transferOutcome.updatedDestination().balance())
                .build();
    }
}
