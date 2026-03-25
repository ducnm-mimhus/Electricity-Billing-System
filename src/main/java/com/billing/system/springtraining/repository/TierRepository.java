package com.billing.system.springtraining.repository;

import com.billing.system.springtraining.entity.Tier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TierRepository extends JpaRepository<Tier, Integer> {
}
