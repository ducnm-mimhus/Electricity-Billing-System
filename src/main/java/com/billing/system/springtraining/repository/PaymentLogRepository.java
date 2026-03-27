package com.billing.system.springtraining.repository;

import com.billing.system.springtraining.document.PaymentLog;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentLogRepository extends MongoRepository<PaymentLog, String> {
    Optional<PaymentLog> findByUserIdAndBillingMonth(Long userId, String billingMonth);

    List<PaymentLog> findByUserIdOrderByBillingMonthDesc(Long userId);
}