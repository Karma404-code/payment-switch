package com.mnps.payment.card.entity;

import jakarta.json.Json;
import jakarta.json.JsonObject;

import java.time.LocalDate;
import java.util.Arrays;

public record CardTransactionRequest(
        String cardNumber,
        LocalDate expirationDate,
        String cardHolderName,
        int cardCode,
        String address
) {
    public JsonObject toJson() {
        return Json.createObjectBuilder()
                .add("cardNumber", cardNumber)
                .add("expirationDate", expirationDate.toString())
                .add("cardHolderName", cardHolderName)
                .add("cardCode", cardCode)
                .add("address", address)
                .build();
    }

    public static CardTransactionRequest fromJson(JsonObject json) {
        return new CardTransactionRequest(
                json.getString("cardNumber"),
                toDate(json.getString("expirationDate")),
                json.getString("cardHolderName"),
                json.getInt("cardCode"),
                json.getString("address"));
    }

    private static LocalDate toDate(String date) {
        var split = Arrays.stream(date.split("-"))
                .map(Integer::parseInt)
                .toArray(Integer[]::new);
        return LocalDate.of(split[0], split[1], split[2]);
    }
}
