package com.mnps.payment.qr.boundary;

import com.mnps.payment.shared.exception.BadRequestException;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.StringReader;

@RestController("/qr-payments")
public class QrPaymentsController {

    @Autowired QrPaymentFacade facade;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<JsonObject> pay(@RequestBody String body) throws BadRequestException {
        JsonObject requestJson;
        try (var reader = Json.createReader(new StringReader(body))) {
            requestJson = reader.readObject();
        } catch (Exception ex) {
            throw new BadRequestException("Invalid Json Payload");
        }
        return facade.process(requestJson);
    }
}
