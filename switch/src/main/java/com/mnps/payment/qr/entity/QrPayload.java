package com.mnps.payment.qr.entity;

import jakarta.json.Json;
import jakarta.json.JsonObject;

import java.math.BigDecimal;

public record QrPayload(String merchantId,
                        BigDecimal amount,
                        int currencyCode,
                        PointOfInitiation pointOfInitiation) {


    public enum PointOfInitiation {
        STATIC, DYNAMIC;

        static PointOfInitiation fromString(String value) {
            return switch (value) {
                case "static" -> STATIC;
                case "dynamic" -> DYNAMIC;
                default -> throw new  IllegalArgumentException("Invalid PointOfInitiation: " + value);
            };
        }
    }
    public JsonObject toJson() {
        return Json.createObjectBuilder()
                .add("merchantId", merchantId)
                .add("amount", amount.toString())
                .add("currencyCode", currencyCode)
                .add("pointOfInitiation", pointOfInitiation.name().toLowerCase())
                .build();
    }

    public static QrPayload fromJson(JsonObject jsonObject) {
        return new QrPayload(
                jsonObject.getString("merchantId"),
                jsonObject.getJsonNumber("amount").bigDecimalValue(),
                jsonObject.getInt("currencyCode"),
                PointOfInitiation.fromString(jsonObject.getString("pointOfInitiation")));
    }
}
