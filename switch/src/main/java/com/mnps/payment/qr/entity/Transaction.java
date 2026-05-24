package com.mnps.payment.qr.entity;

import java.math.BigDecimal;

public record Transaction(BigDecimal amount,
                          int currencyCode) {
}
