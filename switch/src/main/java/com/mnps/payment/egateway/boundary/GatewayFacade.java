package com.mnps.payment.egateway.boundary;

import com.mnps.payment.egateway.entity.TransactionType;
import com.mnps.payment.qr.boundary.QrPaymentFacade;
import com.mnps.payment.shared.exception.control.BadRequestException;
import jakarta.json.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GatewayFacade {

    @Autowired QrPaymentFacade qrPaymentFacade;

    public JsonObject process(JsonObject jsonBody) {
        TransactionType type;
        String payerAccountId = "Payer-001"; // for QR transaction

        try {
            type =  TransactionType.valueOf(jsonBody.getString("transactionType"));
            //payerAccountId = jsonBody.getString("payerAccountId");
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new BadRequestException("Invalid or missing transactionType");
        }
        return switch (type) {
            case QR_PAYMENT -> qrPaymentFacade.process(jsonBody, payerAccountId);
        };
    }
}
