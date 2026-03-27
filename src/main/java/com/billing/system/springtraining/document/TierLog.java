package com.billing.system.springtraining.document;

import com.billing.system.springtraining.dto.TierDto;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "tiers_history")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@CompoundIndex(name = "created_idx", def = "{'createdAt': -1}")
public class TierLog {
    @Id
    private String id;
    private String changeBy;
    private List<TierDto> tiersSnapshot;
    private TierLogStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
