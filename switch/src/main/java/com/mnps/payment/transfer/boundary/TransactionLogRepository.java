package com.mnps.payment.transfer.boundary;

import com.mnps.payment.transfer.entity.TransactionLog;
import org.springframework.data.jpa.repository.JpaRepository;

interface TransactionLogRepository extends JpaRepository<TransactionLog, Long> {
}
