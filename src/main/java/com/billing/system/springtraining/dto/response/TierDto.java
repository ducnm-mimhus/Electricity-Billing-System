package com.billing.system.springtraining.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TierDto {
    private Integer tier;
    private Integer startRange;
    private Integer endRange;
    private Double preTierCost;
    private Double currentPrice;
}
