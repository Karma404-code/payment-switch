package com.mnps.payment.fraud.control;

public sealed interface FraudResult {
    record Approved() implements FraudResult {}
    record Rejected(String reason) implements FraudResult {}
}
