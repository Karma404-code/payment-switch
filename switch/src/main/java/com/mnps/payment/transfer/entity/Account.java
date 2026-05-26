package com.mnps.payment.transfer.entity;

import jakarta.json.Json;
import jakarta.json.JsonObject;

import java.math.BigDecimal;

public record Account(
        String accountId,
        String ownerName,
        BigDecimal balance,
        int currencyCode) {

    public Account debit(BigDecimal amount) {
        if (balance.compareTo(amount) < 0) {
            throw new IllegalStateException("insufficient balance");
        }
        return new Account(accountId, ownerName, balance.subtract(amount), currencyCode);
    }

    public Account credit(BigDecimal amount) {
        return new Account(accountId, ownerName, balance.add(amount), currencyCode);
    }

    public JsonObject toJson() {
        return Json.createObjectBuilder()
                .add("accountId", accountId)
                .add("ownerName", ownerName)
                .add("balance", balance)
                .add("currencyCode", currencyCode)
                .build();
    }

    public static Account fromJson(JsonObject jsonBody) {
        return new Account(
                jsonBody.getString("accountId"),
                jsonBody.getString("ownerName"),
                jsonBody.getJsonNumber("balance").bigDecimalValue(),
                jsonBody.getInt("currencyCode"));
    }
}
