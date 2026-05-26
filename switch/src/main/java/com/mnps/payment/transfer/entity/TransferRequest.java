package com.mnps.payment.transfer.entity;

import jakarta.json.Json;
import jakarta.json.JsonObject;

import java.math.BigDecimal;

public record TransferRequest(
        String sourceAccountId,
        String destinationAccountId,
        BigDecimal amount,
        int currencyCode,
        String reference
) {

    public JsonObject toJson() {
        return Json.createObjectBuilder()
                .add("sourceAccountId", sourceAccountId)
                .add("destinationAccountId", destinationAccountId)
                .add("amount", amount)
                .add("currencyCode", currencyCode)
                .add("reference", reference)
                .build();
    }

    public static TransferRequest fromJson(JsonObject jsonBody) {
        return new TransferRequest(
                jsonBody.getString("sourceAccountId"),
                jsonBody.getString("destinationAccountId"),
                jsonBody.getJsonNumber("amount").bigDecimalValue(),
                jsonBody.getInt("currencyCode"),
                jsonBody.getString("reference")
        );
    }
}
