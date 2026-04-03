package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.response.TierDto;
import com.billing.system.springtraining.dto.response.TierLogDto;

import java.util.List;

public interface TierService {
    List<TierDto> getAllTier();
    void updateAllTier(List<TierDto> newTiers);
    List<TierLogDto> getAllTierLog();
}
