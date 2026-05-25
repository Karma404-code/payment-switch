package com.mnps.payment.qr.control;

import com.mnps.payment.qr.entity.Acquirer;
import com.mnps.payment.qr.entity.Merchant;
import com.mnps.payment.qr.entity.QrPayload;
import com.mnps.payment.qr.entity.Transaction;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class QrPaymentProcessorTests {

    QrPayload validPayload = new QrPayload(
            "GW12345",
            QrPayload.PointOfInitiation.STATIC,
            new Merchant(123, "Shop", 9999, "City",
                    "MY", ""),
            new Acquirer(501664, "A0000006150001"),
            new Transaction(BigDecimal.TEN, 458)
    );

    @Test
    void initiate_validPayload_returnSuccess() {
        var outcome = QrPaymentProcessor.initiate(validPayload);
        assertThat(outcome).isInstanceOf(QrPaymentOutcome.Success.class);
    }

    @Test
    void Initiate_missingGatewayTransactionId_returnInvalidPayload() {
        var invalidPayload = new QrPayload(
                null,
                QrPayload.PointOfInitiation.STATIC,
                validPayload.merchant(),
                validPayload.acquirer(),
                validPayload.transaction()
        );

        var outcome = QrPaymentProcessor.initiate(invalidPayload);
        assertThat(outcome)
                .isInstanceOf(QrPaymentOutcome.InvalidPayload.class)
                .extracting("reason")
                .isEqualTo("gatewayTransactionId is missing");
    }

    @Test
    void Initiate_nullMerchant_returnInvalidPayload() {
        var invalidPayload = new QrPayload(
                validPayload.gatewayTransactionId(),
                validPayload.pointOfInitiation(),
                null,
                validPayload.acquirer(),
                validPayload.transaction()
        );
        var outcome = QrPaymentProcessor.initiate(invalidPayload);
        assertThat(outcome)
                .isInstanceOf(QrPaymentOutcome.InvalidPayload.class)
                .extracting("reason")
                .isEqualTo("merchant information is missing");
    }
}

