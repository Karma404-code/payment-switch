package com.mnps.payment.egateway.boundary;

import com.mnps.payment.egateway.entity.TransactionType;
import com.mnps.payment.qr.boundary.QrPaymentFacade;
import com.mnps.payment.qr.control.QrPaymentProcessor;
import com.mnps.payment.transfer.entity.TransferRequest;
import jakarta.json.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GatewayFacade {

    @Autowired
    QrPaymentFacade qrPaymentFacade;
    public JsonObject process(JsonObject jsonBody) {
        var type =  TransactionType.valueOf(jsonBody.getString("transactionType"));
        return switch (type) {
            case QR_PAYMENT -> qrPaymentFacade.process(jsonBody);
        };
    }
}
