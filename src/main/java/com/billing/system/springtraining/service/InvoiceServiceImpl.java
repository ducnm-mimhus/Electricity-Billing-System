package com.billing.system.springtraining.service;

import com.billing.system.springtraining.enums.PaymentStatus;
import com.billing.system.springtraining.document.PaymentLog;
import com.billing.system.springtraining.dto.response.InvoiceDto;
import com.billing.system.springtraining.dto.response.PaymentLogDto;
import com.billing.system.springtraining.entity.Invoice;
import com.billing.system.springtraining.enums.InvoiceStatus;
import com.billing.system.springtraining.entity.Tier;
import com.billing.system.springtraining.repository.InvoiceRepository;
import com.billing.system.springtraining.repository.TierRepository;
import com.billing.system.springtraining.repository.PaymentLogRepository;
import com.billing.system.springtraining.repository.UserRepository;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final TierRepository tierRepository;
    private final UserRepository userRepository;
    private final PaymentLogRepository paymentLogRepository;
    private final TierService tierService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public InvoiceDto createInvoice(Long userId, Double newIndex) {
        Invoice oldInvoice = invoiceRepository.getInvoiceByUserId(userId).orElseGet(() -> {
                    Invoice newInvoice = new Invoice();
                    newInvoice.setUser(userRepository.findById(userId)
                            .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId)));
                    newInvoice.setNewIndex(0.0);
                    return newInvoice;
                }
        );

        Double totalKwh = newIndex - oldInvoice.getNewIndex();
        if (totalKwh < 0) {
            throw new ValidationException("New index mustn't be less than old index!");
        }

        Tier tier = tierRepository.findTierByKwh(totalKwh);
        if (tier == null) {
            throw new ValidationException("No matching tier found.");
        }
        Double totalAmount = totalKwh > 0 ? tier.getPreTierCost() + (totalKwh - tier.getStartRange() + 1) * tier.getCurrentPrice() : 0;

        Invoice invoice = new Invoice();
        invoice.setId(oldInvoice.getId());
        invoice.setUser(oldInvoice.getUser());
        invoice.setOldIndex(oldInvoice.getNewIndex());
        invoice.setNewIndex(newIndex);
        invoice.setTierReached(tier.getTier());
        invoice.setTotalKwh(totalKwh);
        invoice.setTotalAmount(totalAmount);
        invoice.setBillingMonth(LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMM")));
        invoice.setStatus(InvoiceStatus.PENDING);
        invoiceRepository.save(invoice);

        PaymentLog paymentLog = paymentLogRepository.findByUserIdAndBillingMonth(userId, invoice.getBillingMonth())
                .orElse(new PaymentLog());

        paymentLog.setUserId(userId);
        paymentLog.setFullName(invoice.getUser().getFullName());
        paymentLog.setBillingMonth(invoice.getBillingMonth());
        paymentLog.setOldIndex(invoice.getOldIndex());
        paymentLog.setNewIndex(invoice.getNewIndex());
        paymentLog.setTotalKwh(totalKwh);
        paymentLog.setTotalAmount(totalAmount);
        paymentLog.setTierReached(tier.getTier());
        paymentLog.setAppliedTiers(tierService.getAllTier());
        paymentLog.setStatus(PaymentStatus.PENDING);
        paymentLog.setCreatedAt(LocalDateTime.now());

        paymentLogRepository.save(paymentLog);

        return mapToDto(invoice);
    }

    @Override
    public InvoiceDto getCurrentInvoiceByUserId(Long userId) {
        Invoice invoice = invoiceRepository.getInvoiceByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User has no invoice!"));
        return mapToDto(invoice);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public InvoiceDto updateInvoiceStatusByUserId(Long userId) {
        Invoice invoice = invoiceRepository.getInvoiceByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Invoice not found!"));

        invoice.setStatus(InvoiceStatus.PAID);
        invoiceRepository.save(invoice);

        PaymentLog paymentLog = paymentLogRepository.findByUserIdAndBillingMonth(invoice.getUser().getId(), invoice.getBillingMonth())
                .orElseThrow(() -> new RuntimeException("Don't have invoice of this month!"));
        paymentLog.setStatus(PaymentStatus.PAID);
        paymentLog.setPaymentAt(LocalDateTime.now());
        paymentLogRepository.save(paymentLog);

        return mapToDto(invoice);
    }

    @Override
    public List<PaymentLogDto> getInvoiceHistoryByUserId(Long userId) {
        List<PaymentLog> paymentLogList = paymentLogRepository.findByUserIdOrderByBillingMonthDesc(userId);
        return paymentLogList.stream().map(paymentLog ->  PaymentLogDto.builder()
                .fullName(paymentLog.getFullName())
                .billingMonth(paymentLog.getBillingMonth())
                .oldIndex(paymentLog.getOldIndex())
                .newIndex(paymentLog.getNewIndex())
                .totalKwh(paymentLog.getTotalKwh())
                .totalAmount(paymentLog.getTotalAmount())
                .tierReached(paymentLog.getTierReached())
                .appliedTiers(paymentLog.getAppliedTiers())
                .status(paymentLog.getStatus())
                .createdAt(paymentLog.getCreatedAt())
                .paymentAt(paymentLog.getPaymentAt())
                .build()).toList();
    }

    private InvoiceDto mapToDto(Invoice invoice) {
        return InvoiceDto.builder()
                .userFullName(invoice.getUser().getFullName())
                .oldIndex(invoice.getOldIndex())
                .newIndex(invoice.getNewIndex())
                .totalKwh(invoice.getTotalKwh())
                .tierReached(invoice.getTierReached())
                .totalAmount(invoice.getTotalAmount())
                .billingMonth(invoice.getBillingMonth())
                .status(invoice.getStatus())
                .build();
    }
}
