package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.InvoiceDto;

public interface InvoiceService {
    InvoiceDto createInvoice(Long userId, Double newIndex);
    InvoiceDto getInvoice(Long userId);
    InvoiceDto updateInvoiceStatus(Long userId);
}
