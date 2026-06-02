package com.mnps.payment.egateway.boundary;

import com.mnps.payment.shared.exception.control.BadRequestException;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.StringReader;

@RestController
@RequestMapping("/api")
public class GatewayController {

    @Autowired GatewayFacade gatewayFacade;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<String> transaction(@RequestBody String  requestBody) {
        JsonObject requestJson;
        try (JsonReader reader = Json.createReader(new StringReader(requestBody))) {
            requestJson = reader.readObject();
        } catch (Exception e) {
            throw new BadRequestException("Invalid Json request");
        }
       return ResponseEntity.ok(gatewayFacade.process(requestJson).toString());
    }
}
