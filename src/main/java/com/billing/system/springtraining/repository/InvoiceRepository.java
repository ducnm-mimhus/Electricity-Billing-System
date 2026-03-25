package com.billing.system.springtraining.repository;

import com.billing.system.springtraining.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Optional<Invoice> getInvoiceByUserId(Long userId);
}
