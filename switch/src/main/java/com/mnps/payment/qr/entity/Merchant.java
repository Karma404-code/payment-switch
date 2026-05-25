package com.mnps.payment.qr.entity;

import jakarta.json.Json;
import jakarta.json.JsonObject;

public record Merchant(long id,
                       String name,
                       int categoryCode,
                       String city,
                       String countryCode,
                       String postalCode) {
    public JsonObject toJson() {
        return Json.createObjectBuilder()
                .add("id", id)
                .add("name", name)
                .add("categoryCode", categoryCode)
                .add("city", city)
                .add("countryCode", countryCode)
                .add("postalCode", postalCode)
                .build();
    }

    public static Merchant fromJson(JsonObject jsonObject) {
        return new Merchant(
                jsonObject.getJsonNumber("id").longValue(),
                jsonObject.getString("name"),
                jsonObject.getInt("categoryCode"),
                jsonObject.getString("city"),
                jsonObject.getString("countryCode"),
                jsonObject.getString("postalCode")
        );
    }
}
