package com.billing.system.springtraining.service;

import com.billing.system.springtraining.document.TierLog;
import com.billing.system.springtraining.enums.TierLogStatus;
import com.billing.system.springtraining.dto.response.TierDto;
import com.billing.system.springtraining.dto.response.TierLogDto;
import com.billing.system.springtraining.entity.Tier;
import com.billing.system.springtraining.repository.TierLogRepository;
import com.billing.system.springtraining.repository.TierRepository;
import jakarta.validation.ValidationException;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TierServiceImpl implements TierService {

    private final TierRepository tierRepository;
    private final TierLogRepository tierLogRepository;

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
        tierLogRepository.findByStatus(TierLogStatus.AVAILABLE).ifPresent(oldLog -> {
            oldLog.setStatus(TierLogStatus.EXPIRED);
            oldLog.setUpdatedAt(LocalDateTime.now());
            tierLogRepository.save(oldLog);
        });

        tierRepository.deleteAll();
        List<TierDto> tiers = newTiers.stream().sorted((Comparator.comparingInt(TierDto::getTier))).toList();

        List<Tier> listToSave = getTiers(tiers);

        tierRepository.saveAll(listToSave);
        tierLogRepository.save(
                TierLog.builder()
                        .id(String.valueOf(System.currentTimeMillis()))
                        .changeBy("AMIN")
                        .createdAt(LocalDateTime.now())
                        .tiersSnapshot(newTiers)
                        .status(TierLogStatus.AVAILABLE)
                        .updatedAt(null)
                        .build()
        );
    }

    private static @NonNull List<Tier> getTiers(List<TierDto> tiers) {
        List<Tier> listToSave = new ArrayList<>();
        int nextExpectedStart = 0;
        double preCost = 0;

        for (int i = 0; i < tiers.size(); i++) {
            TierDto tier = tiers.get(i);
            boolean isLast = i == tiers.size() - 1;

            if (tier.getStartRange() != nextExpectedStart) {
                throw new ValidationException("The range of tier is not valid!");
            }

            Tier newTier = new Tier();
            newTier.setTier(tier.getTier());
            newTier.setStartRange(tier.getStartRange());
            newTier.setPreTierCost(preCost);
            newTier.setCurrentPrice(tier.getCurrentPrice());

            if (isLast) {
                newTier.setEndRange(null);
            } else {
                if (tier.getEndRange() == null  || tier.getEndRange() <= tier.getStartRange()) {
                    throw new ValidationException("The range of tier is not valid!");
                }
                newTier.setEndRange(tier.getEndRange());
                nextExpectedStart = tier.getEndRange() + 1;
                    preCost += tier.getCurrentPrice() * (tier.getEndRange() - tier.getStartRange() + (i == 0 ? 0 : 1));
            }
            listToSave.add(newTier);
        }
        return listToSave;
    }

    @Override
    public List<TierLogDto> getAllTierLog() {
        return tierLogRepository.findAll().stream().map(tierLog ->
             TierLogDto.builder()
                    .changeBy(tierLog.getChangeBy())
                    .tiersSnapshot(tierLog.getTiersSnapshot())
                    .updatedAt(tierLog.getUpdatedAt())
                    .createdAt(tierLog.getCreatedAt())
                    .build()
        ).toList();
    }
}
