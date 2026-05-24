package com.mnps.payment.qr.entity;

public record QrPayload(String gatewayTransactionId,
                        PointOfInitiation pointOfInitiation,
                        Merchant merchant,
                        Acquirer acquirer,
                        Transaction transaction) {
    enum PointOfInitiation {
        STATIC, DYNAMIC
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
