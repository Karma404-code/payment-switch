package com.mnps.payment.transfer.control;

import java.math.BigDecimal;
import java.time.Duration;

public interface IssuerSimulator {

    static boolean authorize(String sourceId, String destinationId, BigDecimal amount) {
        try {
            Thread.sleep(
                    // simulate network latency ~ 100ms to 500ms
                    Duration.ofMillis(100 + (long) (Math.random() * 400))
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
        // randomly declines ~ 10% of requests
        return Math.random() >= 0.1;
    }
}
