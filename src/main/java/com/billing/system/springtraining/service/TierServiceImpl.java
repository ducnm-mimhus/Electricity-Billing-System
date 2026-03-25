package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.TierDto;
import com.billing.system.springtraining.entity.Tier;
import com.billing.system.springtraining.repository.TierRepository;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TierServiceImpl implements TierService{

    private final TierRepository tierRepository;

    @Override
    public List<TierDto> getAllTier() {
        return tierRepository.findAll().stream().map(tier -> new TierDto(
                tier.getTier(),
                tier.getStartRange(),
                tier.getEndRange(),
                tier.getPreTierCost(),
                tier.getCurrentPrice()
        )).toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateAllTier(List<TierDto> newTiers) {
        tierRepository.deleteAll();
        List<TierDto> tiers = newTiers.stream().sorted((Comparator.comparingInt(TierDto::getTier))).toList();
        int nextExpectedStart = 0;
        double preCost = 0;
        for (TierDto tier : tiers) {
            if (tier.getStartRange() != nextExpectedStart) {
                throw new ValidationException("The range of tier is not valid!");
            }
            Tier newTier = new Tier();
            newTier.setTier(tier.getTier());
            newTier.setStartRange(tier.getStartRange());
            newTier.setEndRange(tier.getEndRange());
            newTier.setPreTierCost(preCost);
            newTier.setCurrentPrice(tier.getCurrentPrice());

            tierRepository.save(newTier);

            if (tier.getEndRange() != null) {
                nextExpectedStart = tier.getEndRange() + 1;
                preCost += tier.getCurrentPrice() * (tier.getEndRange() - tier.getStartRange() + 1);
            }
        }
    }
}
