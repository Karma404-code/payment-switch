package com.mnps.payment.qr.entity;

import jakarta.json.Json;
import jakarta.json.JsonObject;

public record QrPayload(String gatewayTransactionId,
                        PointOfInitiation pointOfInitiation,
                        Merchant merchant,
                        Acquirer acquirer,
                        Transaction transaction) {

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
                .add("gatewayTransactionId", gatewayTransactionId)
                .add("pointOfInitiation", pointOfInitiation.name().toLowerCase())
                .add("merchant", merchant.toJson())
                .add("acquirer", acquirer.toJson())
                .add("transaction", transaction.toJson())
                .build();
    }

    public static QrPayload fromJson(JsonObject jsonObject) {
        return new QrPayload(
                jsonObject.getString("gatewayTransactionId"),
                PointOfInitiation.fromString(jsonObject.getString("pointOfInitiation")),
                Merchant.fromJson(jsonObject.getJsonObject("merchant")),
                Acquirer.fromJson(jsonObject.getJsonObject("acquirer")),
                Transaction.fromJson(jsonObject.getJsonObject("transaction"))
        );
    }
}

//
//{
//  "gatewayTransactionId": "GW12345",
//  "pointOfInitiation": "static",
//  "merchant": {
//    "id": "123456789",
//    "name": "QRCSDNBHD",
//    "categoryCode": "9999",
//    "city": "BANGI",
//    "countryCode": "MY",
//    "postalCode": ""
//  },
//  "acquirer": {
//    "id": "501664",
//    "applicationId": "A0000006150001"
//  },
//  "transaction": {
//    "amount": 10.0,
//    "currencyCode": "458"
//  }
//}
