package com.mnps.payment.transfer.control;

import com.mnps.payment.transfer.entity.Account;

public sealed interface TransferOutcome {

    record Success(String transactionId, Account updatedSource, Account updatedDestination) implements TransferOutcome {}
    record AccountNotFound(String accountId) implements TransferOutcome {}
    record InsufficientFunds(String sourceId) implements TransferOutcome {}
    record IssuerDeclined(String sourceId) implements TransferOutcome {}
}
