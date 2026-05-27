package com.mnps.payment.transfer.boundary;

import com.mnps.payment.transfer.control.TransferOutcome;
import com.mnps.payment.transfer.control.TransferProcessor;
import com.mnps.payment.transfer.entity.Account;
import com.mnps.payment.transfer.entity.TransferRequest;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class TransferFacade {
    final ConcurrentHashMap<String, Account> accounts = new ConcurrentHashMap<>();
    public TransferOutcome transfer(TransferRequest transferRequest) {
        return TransferProcessor.process(transferRequest, accounts);
    }
}
