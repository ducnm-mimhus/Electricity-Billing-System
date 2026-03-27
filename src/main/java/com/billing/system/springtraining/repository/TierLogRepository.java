package com.billing.system.springtraining.repository;

import com.billing.system.springtraining.document.TierLog;
import com.billing.system.springtraining.document.TierLogStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TierLogRepository extends MongoRepository<TierLog, String> {
    Optional<TierLog> findByStatus(TierLogStatus status);
}
