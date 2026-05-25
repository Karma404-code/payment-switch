package com.mnps.payment.qr.entity;

import jakarta.json.Json;
import jakarta.json.JsonObject;

import java.math.BigDecimal;

public record Transaction(BigDecimal amount,
                          int currencyCode) {
    public JsonObject toJson() {
        return Json.createObjectBuilder()
                .add("amount", amount)
                .add("currencyCode", currencyCode)
                .build();
    }

    public static Transaction fromJson(JsonObject jsonObject) {
        return new Transaction(
                jsonObject.getJsonNumber("amount").bigDecimalValue(),
                jsonObject.getInt("currencyCode"));
    }
}
