package com.billing.system.springtraining.document;

import com.billing.system.springtraining.dto.response.TierDto;
import com.billing.system.springtraining.enums.PaymentStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "payment_history")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
@CompoundIndex(name = "user_month_idx", def = "{'userId': 1, 'billingMonth': -1}")
public class PaymentLog {
    @Id
    private String id;
    private Long userId;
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
