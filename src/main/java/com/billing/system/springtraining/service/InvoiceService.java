package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.response.InvoiceDto;
import com.billing.system.springtraining.dto.response.PaymentLogDto;

import java.util.List;

public interface InvoiceService {
    InvoiceDto createInvoice(Long userId, Double newIndex);
    InvoiceDto getCurrentInvoiceByUserId(Long userId);
    InvoiceDto updateInvoiceStatusByUserId(Long userId);
    List<PaymentLogDto> getInvoiceHistoryByUserId(Long userID);
}
