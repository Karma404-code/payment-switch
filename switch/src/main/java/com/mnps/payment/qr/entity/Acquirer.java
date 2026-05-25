package com.mnps.payment.qr.entity;

import jakarta.json.Json;
import jakarta.json.JsonObject;

public record Acquirer(long id,
                       String applicationId) {
    public JsonObject toJson() {
        return Json.createObjectBuilder()
                .add("id", id)
                .add("applicationId", applicationId)
                .build();
    }

    public static Acquirer fromJson(JsonObject jsonObject) {
        return new Acquirer(
                jsonObject.getJsonNumber("id").longValue(),
                jsonObject.getString("applicationId")
        );
    }
}
