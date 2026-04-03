package com.billing.system.springtraining.controller;

import com.billing.system.springtraining.dto.response.ApiResponseDto;
import com.billing.system.springtraining.dto.response.TierDto;
import com.billing.system.springtraining.dto.response.TierLogDto;
import com.billing.system.springtraining.service.TierService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class TierController {
    private final TierService tierService;

    @GetMapping("/tiers")
    public ResponseEntity<ApiResponseDto<List<TierDto>>> getAll() {
        List<TierDto> allTiers = tierService.getAllTier();
        return ResponseEntity.ok(new ApiResponseDto<>(
                200,
                "Get all tiers successfully!",
                allTiers
        ));
    }

    @PutMapping("/tiers")
    public ResponseEntity<ApiResponseDto<String>> update(@RequestBody List<TierDto> newTiers) {
        tierService.updateAllTier(newTiers);
        return ResponseEntity.ok(new ApiResponseDto<>(
                204,
                "Updated all tiers!",
                null
        ));
    }

    @GetMapping("/tiers/history")
    public ResponseEntity<ApiResponseDto<List<TierLogDto>>> getAllTierLog() {
        List<TierLogDto> tierLogs = tierService.getAllTierLog();
        return ResponseEntity.ok(new ApiResponseDto<>(
                200,
                "Get all history tiers successfully",
                tierLogs
        ));
    }
}
