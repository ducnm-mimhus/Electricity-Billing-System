package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.InvoiceDto;
import com.billing.system.springtraining.entity.Invoice;
import com.billing.system.springtraining.entity.InvoiceStatus;
import com.billing.system.springtraining.entity.Tier;
import com.billing.system.springtraining.repository.InvoiceRepository;
import com.billing.system.springtraining.repository.TierRepository;
import com.billing.system.springtraining.repository.UserRepository;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final TierRepository tierRepository;
    private final UserRepository userRepository;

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

        Double totaKwh = newIndex - oldInvoice.getNewIndex();
        if (totaKwh < 0) {
            throw new ValidationException("New index mustn't be less than old index!");
        }

        Tier tier = tierRepository.findTierByKwh(totaKwh);
        if (tier == null) {
            throw new ValidationException("No matching tier found.");
        }
        Double totalAmount = totaKwh > 0 ? tier.getPreTierCost() + (totaKwh - tier.getStartRange() + 1) * tier.getCurrentPrice() : 0;

        Invoice invoice = new Invoice();
        invoice.setId(oldInvoice.getId());
        invoice.setUser(oldInvoice.getUser());
        invoice.setOldIndex(oldInvoice.getNewIndex());
        invoice.setNewIndex(newIndex);
        invoice.setTierReached(tier.getTier());
        invoice.setTotalKwh(totaKwh);
        invoice.setTotalAmount(totalAmount);
        invoice.setBillingMonth(LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMM")));
        invoice.setStatus(InvoiceStatus.PENDING);
        invoiceRepository.save(invoice);

        return mapToDto(invoice);
    }

    @Override
    public InvoiceDto getInvoice(Long userId) {
        Invoice invoice = invoiceRepository.getInvoiceByUserId(userId)
                .orElseThrow(() -> new RuntimeException("User has no invoice!"));
        return mapToDto(invoice);
    }

    @Override
    public InvoiceDto updateInvoiceStatus(Long userId) {
        Invoice invoice = invoiceRepository.getInvoiceByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Invoice not found!"));

        invoice.setStatus(InvoiceStatus.PAID);
        invoiceRepository.save(invoice);
        return mapToDto(invoice);
    }

    private InvoiceDto mapToDto(Invoice invoice) {
        return new InvoiceDto(
                invoice.getUser().getFullName(),
                invoice.getOldIndex(),
                invoice.getNewIndex(),
                invoice.getTotalKwh(),
                invoice.getTierReached(),
                invoice.getTotalAmount(),
                invoice.getBillingMonth(),
                invoice.getStatus()
        );
    }
}
