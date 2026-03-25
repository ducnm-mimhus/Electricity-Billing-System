package com.billing.system.springtraining.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tiers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Positive(message = "Electricity tier must be a positive integer!")
    private Integer tier;

    @Column(nullable = false)
    @PositiveOrZero
    private Integer startRange;

    @Min(value = 0, message = "End range of one tier must be a positive!")
    private Integer endRange;

    @PositiveOrZero
    private Double preTierCost;

    @Column(nullable = false)
    @Positive(message = "Price must be a positive!")
    private Double currentPrice;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
