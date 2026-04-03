package com.billing.system.springtraining.dto.response;

import com.billing.system.springtraining.enums.InvoiceStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceDto {
    private String userFullName;
    private Double oldIndex;
    private Double newIndex;
    private Double totalKwh;
    private Integer tierReached;
    private Double totalAmount;
    private String billingMonth;
    private InvoiceStatus status;
}
