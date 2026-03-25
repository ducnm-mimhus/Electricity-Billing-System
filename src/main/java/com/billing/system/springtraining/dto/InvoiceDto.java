package com.billing.system.springtraining.dto;

import com.billing.system.springtraining.entity.InvoiceStatus;
import lombok.Data;

@Data
public class InvoiceDto {
    private Double oldIndex;
    private Double newIndex;
    private Double totalKwh;
    private Integer tierReached;
    private Double totalAmount;
    private String billingMonth;
    private InvoiceStatus status;
}
