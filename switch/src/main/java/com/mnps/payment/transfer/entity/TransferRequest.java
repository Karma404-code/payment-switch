package com.mnps.payment.transfer.entity;

import java.math.BigDecimal;

public record TransferRequest(
        String sourceAccountId,
        String destinationAccountId,
        BigDecimal amount,
        int currencyCode,
        String reference
) { }
