package com.billing.system.springtraining.dto;

import com.billing.system.springtraining.document.TierLogStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor @AllArgsConstructor
public class TierLogDto {
    private String changeBy;
    private List<TierDto> tiersSnapshot;
    private TierLogStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
