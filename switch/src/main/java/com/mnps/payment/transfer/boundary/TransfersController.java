package com.mnps.payment.transfer.boundary;

import com.mnps.payment.shared.exception.BadRequestException;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.StringReader;

@RestController
public class TransfersController {

    @Autowired
    TransferFacade facade;

    @PostMapping("/transfers")
    public ResponseEntity<JsonObject> transfer(@RequestBody String body) {
        JsonObject jsonBody;
        try (var reader = Json.createReader(new StringReader(body))) {
            jsonBody = reader.readObject();
        } catch (Exception ex) {
            throw new BadRequestException("Invalid json object");
        }
        return ResponseEntity.ok(facade.transfer(jsonBody));
    }
}
