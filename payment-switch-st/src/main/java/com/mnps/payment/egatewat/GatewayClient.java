package com.mnps.payment.egatewat;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import org.springframework.web.client.RestTemplate;

import java.io.StringReader;

public class GatewayClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;

    GatewayClient(String url) {
        restTemplate = new RestTemplate();
        this.baseUrl = url;
    }

    /**
     * Sends a payment request to the e‑gateway and returns the JSON response.
     *
     * @param payload the full JSON body (including "transactionType")
     * @return the response body as JsonObject
     */
    public JsonObject postPayment(JsonObject payload) {
        String response = restTemplate.postForObject(baseUrl + "/api", payload.toString(), String.class);
        try (var reader = Json.createReader(new StringReader(response))) {
            return reader.readObject();
        }
    }
}
