package com.mnps.payment.transfer.control;

import com.mnps.payment.transfer.entity.Account;
import com.mnps.payment.transfer.entity.TransferRequest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;

public class TransferProcessorTests {
    String sourceId = "acc-001";
    String destinationId = "acc-002";
    String nullId = "acc-null";
    int nprCode = 524;
    BigDecimal initialBalance = BigDecimal.valueOf(100);
    BigDecimal validAmount = BigDecimal.valueOf(20);
    BigDecimal invalidAmount = BigDecimal.valueOf(500);

    Map<String, Account> createAccounts() {
        var accounts = new HashMap<String, Account>();
        accounts.put(sourceId, new Account(sourceId, "source", initialBalance, nprCode ));
        accounts.put(destinationId, new Account(destinationId, "destination", initialBalance, nprCode ));
        return accounts;
    }

    @Test
    void process_nullSource_returnAccountNotFound() {
        var accounts = createAccounts();
        TransferRequest request = new TransferRequest(
                nullId,
                destinationId,
                validAmount,
                nprCode,
                "test");
        TransferOutcome outcome = TransferProcessor.process(request, accounts);
        assertThat(outcome)
                .isInstanceOf(TransferOutcome.AccountNotFound.class)
                .extracting("accountId")
                .isEqualTo(nullId);
    }

    @Test
    void process_nullDestination_returnsAccountNotFound() {
        var accounts = createAccounts();
        TransferRequest request = new TransferRequest(
                sourceId,
                nullId,
                validAmount,
                nprCode,
                "test");
        TransferOutcome outcome = TransferProcessor.process(request, accounts);
        assertThat(outcome)
                .isInstanceOf(TransferOutcome.AccountNotFound.class)
                .extracting("accountId")
                .isEqualTo(nullId);
    }

    @Test
    void process_amountGreaterThanBalance_returnInsufficientBalance() {
        var accounts = createAccounts();
        TransferRequest request = new TransferRequest(
                sourceId,
                destinationId,
                invalidAmount,
                nprCode,
                "test"
        );
        TransferOutcome outcome = TransferProcessor.process(request, accounts);
        assertThat(outcome)
                .isInstanceOf(TransferOutcome.InsufficientFunds.class)
                .extracting("sourceId")
                .isEqualTo(sourceId);
    }

    @Test
    void process_validRequest_returnSuccess() {
        var accounts = createAccounts();
        TransferRequest request = new TransferRequest(
                sourceId,
                destinationId,
                validAmount,
                nprCode,
                "test"
        );
        TransferOutcome outcome = TransferProcessor.process(request, accounts);
        assertThat(outcome).isInstanceOf(TransferOutcome.Success.class);

        var success = (TransferOutcome.Success) outcome;
        assertThat(success.transactionId()).isNotBlank();
        assertThat(success.updatedSource().balance()).isEqualByComparingTo(initialBalance.subtract(validAmount));
        assertThat(success.updatedDestination().balance()).isEqualByComparingTo(initialBalance.add(validAmount));
        assertThat(accounts)
            .contains(entry(sourceId, success.updatedSource()))
            .contains(entry(destinationId, success.updatedDestination()));
    }
}
