package com.mnps.payment.transfer.control;

import com.mnps.payment.transfer.entity.Account;
import com.mnps.payment.transfer.entity.TransferRequest;

import java.util.Map;
import java.util.UUID;

public interface TransferProcessor {
    static TransferOutcome process(TransferRequest request,
                                   Map<String, Account> accounts) {
        var source = accounts.get(request.sourceAccountId());
        if (source == null) {
            return new TransferOutcome.AccountNotFound(request.sourceAccountId());
        }

        var destination = accounts.get(request.destinationAccountId());
        if (destination == null) {
            return new TransferOutcome.AccountNotFound(request.destinationAccountId());
        }

        boolean approved = IssuerSimulator.authorize(source.accountId(),
                destination.accountId(),
                request.amount());

        if (!approved) {
            return new TransferOutcome.IssuerDeclined(source.accountId());
        }

        if (source.balance().compareTo(request.amount()) < 0) {
            return new TransferOutcome.InsufficientFunds(request.sourceAccountId());
        }
        var updatedSource = source.debit(request.amount());
        var updatedDestination = destination.credit(request.amount());

        accounts.put(request.sourceAccountId(), updatedSource);
        accounts.put(request.destinationAccountId(), updatedDestination);

        var txnId = UUID.randomUUID().toString();
        return new TransferOutcome.Success(txnId, updatedSource, updatedDestination);
    }
}
