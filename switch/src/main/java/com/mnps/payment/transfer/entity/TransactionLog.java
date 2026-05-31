package com.mnps.payment.transfer.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class TransactionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String sourceAccountId;
    private String destinationAccountId;
    private BigDecimal amount;
    private int currencyCode;
    private String status;
    private String reference;
    private LocalDateTime timeStamp;

    public TransactionLog() {}

    public TransactionLog(String sourceAccountId, String destinationAccountId,
                          BigDecimal amount, int currencyCode,
                          String status, String reference) {
        this.sourceAccountId = sourceAccountId;
        this.destinationAccountId = destinationAccountId;
        this.amount = amount;
        this.currencyCode = currencyCode;
        this.status = status;
        this.reference = reference;
        this.timeStamp = LocalDateTime.now();
    }

}


