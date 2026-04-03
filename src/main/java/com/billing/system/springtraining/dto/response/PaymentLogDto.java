package com.billing.system.springtraining.dto.response;

import com.billing.system.springtraining.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentLogDto {
    private String fullName;
    private String billingMonth;

    private Double oldIndex;
    private Double newIndex;
    private Double totalKwh;

    private Double totalAmount;
    private Integer tierReached;
    private List<TierDto> appliedTiers;

    private PaymentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime paymentAt;
}
