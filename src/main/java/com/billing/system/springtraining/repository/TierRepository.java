package com.billing.system.springtraining.repository;

import com.billing.system.springtraining.entity.Tier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TierRepository extends JpaRepository<Tier, Integer> {
    @Query("SELECT t FROM Tier t WHERE :kwh >= t.startRange AND :kwh <= t.endRange")
    Tier findTierByKwh(@Param("kwh") Double kwh);
}
