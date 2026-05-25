package com.mnps.payment.qr.boundary;

import com.mnps.payment.qr.control.QrPaymentOutcome;
import com.mnps.payment.qr.control.QrPaymentProcessor;
import com.mnps.payment.qr.entity.QrPayload;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class QrPaymentFacade {

    ResponseEntity<JsonObject> process(JsonObject requestJson) {
        QrPayload qrPayload = QrPayload.fromJson(requestJson);
        QrPaymentOutcome outcome = QrPaymentProcessor.initiate(qrPayload);

        return switch (outcome) {
            case QrPaymentOutcome.Success success -> successResponse(success.qrPayload());
            case QrPaymentOutcome.InvalidPayload invalid -> ResponseEntity.badRequest().body(errorJson(invalid.reason()));
            case QrPaymentOutcome.InsufficientFunds ignored -> ResponseEntity.unprocessableContent().body(errorJson("Insufficient Funds"));
        };
    }

    ResponseEntity<JsonObject> successResponse(QrPayload qrPayload) {
        // transferFacade.transfer(qrPayload)
        var responseJson = qrPayload.toJson();
        return ResponseEntity.ok(responseJson);
    }

    JsonObject errorJson(String reason) {
        return Json.createObjectBuilder()
                .add("error", reason)
                .build();
    }
}
