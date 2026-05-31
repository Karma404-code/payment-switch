package com.mnps.payment.shared.exception.control;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class FraudDetectedException extends RuntimeException {
    public FraudDetectedException(String reason) {
        super(reason);
    }
}
