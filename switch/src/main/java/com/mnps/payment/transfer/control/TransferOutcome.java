package com.mnps.payment.transfer.control;

import com.mnps.payment.transfer.entity.Account;

public sealed interface TransferOutcome permits
        TransferOutcome.Success,
        TransferOutcome.AccountNotFound,
        TransferOutcome.InsufficientFunds {

    record Success(String transactionId, Account updatedSource, Account updatedDestination) implements TransferOutcome {}
    record AccountNotFound(String accountId) implements TransferOutcome {}
    record InsufficientFunds(String accountId) implements TransferOutcome {}
}
