package com.mnps.payment.st.client;

import com.mnps.payment.SwitchApplication;
import jakarta.json.Json;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.io.BufferedReader;
import java.io.StringReader;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
    classes = SwitchApplication.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class GatewayIT {

    @LocalServerPort
    int port;

    GatewayClient client;

    @BeforeEach
    void setUp() {
        client = new GatewayClient("http://localhost:" + port);
    }

    @Test
    void validQrPayment_returnsSuccess() {
        var request = Json.createObjectBuilder()
            .add("transactionType", "QR_PAYMENT")
            .add("gatewayTransactionId", "GW-001")
            .add("pointOfInitiation", "static")
            .add("merchant", Json.createObjectBuilder()
                .add("id", "1")
                .add("name", "Test Shop")
                .add("categoryCode", "1234")
                .add("city", "Kathmandu")
                .add("countryCode", "NP")
                .add("postalCode", "44600"))
            .add("acquirer", Json.createObjectBuilder()
                .add("id", "501664")
                .add("applicationId", "APP01"))
            .add("transaction", Json.createObjectBuilder()
                .add("amount", 100.50)
                .add("currencyCode", 524))
            .build();

        var response = client.postPayment(request);

        assertThat(response.getString("transactionId")).isNotBlank();
        assertThat(response.getJsonObject("payload")).isNotNull();
    }
}