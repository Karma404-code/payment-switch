package com.mnps.payment.fraud.control;

import com.mnps.payment.transfer.entity.TransferRequest;

public interface FraudAnalyzer {
    static FraudResult evaluate(TransferRequest request) {
        
        return new FraudResult.Approved();
    }
}
