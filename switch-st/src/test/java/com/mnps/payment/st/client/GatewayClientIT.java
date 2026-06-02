package com.mnps.payment.st.client;

import com.mnps.payment.SwitchApplication;
import com.mnps.payment.transfer.boundary.TransferFacade;
import com.mnps.payment.transfer.entity.Account;
import jakarta.json.Json;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
    classes = SwitchApplication.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class GatewayClientIT {

    @LocalServerPort int port;
    @Autowired TransferFacade transferFacade;

    GatewayClient client;

    @BeforeEach
    void setUp() {
        client = new GatewayClient("http://localhost:" + port);

        // ensure required amount exists
        transferFacade.addAccount(new Account(
                "Payer-001",
                "source",
                BigDecimal.valueOf(1000),
                542));
        transferFacade.addAccount(new Account(
                "Merchant-001",
                "destination",
                BigDecimal.valueOf(1000),
                542));
    }

    @Test
    void validQrPayment_returnsSuccess() {
        var request = Json.createObjectBuilder()
                .add("transactionType", "QR_PAYMENT")
                .add("merchantId", "Merchant-001")
                .add("amount", 100.50)
                .add("currencyCode", 524)
                .add("pointOfInitiation", "static")
                .build();

        var response = client.postPayment(request);

        assertThat(response.getString("transactionId")).isNotBlank();
        assertThat(response.getJsonObject("QrPayload")).isNotNull();
    }
}