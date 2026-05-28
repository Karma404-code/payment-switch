package com.mnps.payment.st.client;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import java.io.StringReader;

public class GatewayClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public GatewayClient(String baseUrl) {
        this.restTemplate = new RestTemplate();
        this.baseUrl = baseUrl;
    }

    public JsonObject postPayment(JsonObject payload) {
        // Set Content-Type to application/json
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(payload.toString(), headers);

        String response = restTemplate.postForObject(
            baseUrl + "/api", entity, String.class);
        try (var reader = Json.createReader(new StringReader(response))) {
            return reader.readObject();
        }
    }
}