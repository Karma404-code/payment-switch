package com.mnps.payment.qr.control;

import com.mnps.payment.qr.entity.Acquirer;
import com.mnps.payment.qr.entity.Merchant;
import com.mnps.payment.qr.entity.QrPayload;
import com.mnps.payment.qr.entity.Transaction;
import com.mnps.payment.shared.exception.control.BadRequestException;
import com.mnps.payment.transfer.boundary.TransferFacade;
import com.mnps.payment.transfer.control.TransferOutcome;
import com.mnps.payment.transfer.entity.Account;
import com.mnps.payment.transfer.entity.TransferRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class QrPaymentProcessorTests {

    @Mock
    TransferFacade transferFacade;
    String payerId = "Payer-001";
    QrPayload validPayload = new QrPayload(
            "gatewayId",
            QrPayload.PointOfInitiation.STATIC,
            new Merchant("M-001", "shop", 123, "city", "NP", ""),
            new Acquirer("A-001", "appId"),
            new Transaction(BigDecimal.TEN, 422));

    @Test
    void initiate_validPayload_returnSuccess() {
        var sourceAccount = new Account("ACC-src", "source", BigDecimal.valueOf(1000), 424);
        var destAccount = new Account("ACC-dest", "dest", BigDecimal.valueOf(2000), 424);
        when(transferFacade.transfer(any(TransferRequest.class)))
                .thenReturn(new TransferOutcome.Success("TXN-001", sourceAccount, destAccount));

        var outcome = QrPaymentProcessor.initiate(validPayload, transferFacade, payerId);
        assertThat(outcome).isInstanceOf(TransferOutcome.Success.class)
                .extracting("transactionId").isEqualTo("TXN-001");
    }

    @Test
    void initiate_nullMerchant_returnBadRequest() {
        var invalidPayload = new QrPayload(
                validPayload.gatewayTransactionId(),
                validPayload.pointOfInitiation(),
                null,
                validPayload.acquirer(),
                validPayload.transaction());

        assertThatThrownBy(() -> QrPaymentProcessor.initiate(invalidPayload, transferFacade, payerId))
                .isInstanceOf(BadRequestException.class);
    }

}