package com.billing.system.springtraining.entity;

import com.billing.system.springtraining.enums.InvoiceStatus;
import jakarta.persistence.*;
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
@Table(name = "invoices")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, referencedColumnName = "id")
    private User user;

    @Column(nullable = false)
    @PositiveOrZero
    private Double oldIndex;

    @Column(nullable = false)
    @PositiveOrZero
    private Double newIndex;

    @Column(nullable = false)
    @Positive
    private Integer tierReached;

    @Column(nullable = false)
    @PositiveOrZero
    private Double totalKwh;

    @Column(nullable = false)
    @PositiveOrZero
    private Double totalAmount;

    @Column(length = 6)
    private String billingMonth;

    @Enumerated(EnumType.STRING)
    private InvoiceStatus status;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
