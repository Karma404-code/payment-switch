package com.mnps.payment.transfer.boundary;

import com.mnps.payment.transfer.control.TransferOutcome;
import com.mnps.payment.transfer.control.TransferProcessor;
import com.mnps.payment.transfer.entity.Account;
import com.mnps.payment.transfer.entity.TransactionLog;
import com.mnps.payment.transfer.entity.TransferRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class TransferFacade {

    @Autowired TransactionLogRepository logRepository;

    final ConcurrentHashMap<String, Account> accounts = new ConcurrentHashMap<>();

    @Transactional
    public TransferOutcome transfer(TransferRequest transferRequest) {
        var outcome =  TransferProcessor.process(transferRequest, accounts);

        var log = new TransactionLog(
            transferRequest.sourceAccountId(),
            transferRequest.destinationAccountId(),
            transferRequest.amount(),
            transferRequest.currencyCode(),
            outcome instanceof TransferOutcome.Success ? "success" : "failed",
            transferRequest.reference()
        );
        logRepository.save(log);
        return outcome;
    }

    /**
     * for tests - register an account in in-memory ledger
     */
    public void addAccount(Account account) {
        accounts.put(account.accountId(), account);
    }

    /**
     *  for tests - clear in-memory ledger
     */
    public void clearAccounts() {
        accounts.clear();
    }
}
