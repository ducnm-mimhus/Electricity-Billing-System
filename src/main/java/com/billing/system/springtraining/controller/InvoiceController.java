package com.billing.system.springtraining.controller;

import com.billing.system.springtraining.dto.ApiResponseDto;
import com.billing.system.springtraining.dto.InvoiceDto;
import com.billing.system.springtraining.dto.InvoiceRequest;
import com.billing.system.springtraining.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/invoice")
@RequiredArgsConstructor
public class InvoiceController {
    private final InvoiceService invoiceService;

    @PostMapping
    public ResponseEntity<ApiResponseDto<InvoiceDto>> create(@RequestBody InvoiceRequest invoiceRequest) {
        InvoiceDto invoiceDto = invoiceService.createInvoice(invoiceRequest.getUserId(), invoiceRequest.getNewIndex());
        System.out.printf("User ID: %d, new index: %f", invoiceRequest.getUserId(), invoiceRequest.getNewIndex());
        return ResponseEntity.ok(new ApiResponseDto<>(
                201,
                "Create invoice successfully!",
                invoiceDto
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<InvoiceDto>> get(@PathVariable Long id) {
        InvoiceDto invoiceDto = invoiceService.getCurrentInvoiceByUserId(id);
        return ResponseEntity.ok(new ApiResponseDto<>(
                200,
                "Successfully",
                invoiceDto
        ));
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<ApiResponseDto<InvoiceDto>> updateStatus(@PathVariable Long id) {
        InvoiceDto invoiceDto = invoiceService.updateInvoiceStatusByUserId(id);
        return ResponseEntity.ok(new ApiResponseDto<>(
                204,
                "Invoice status updated to PAID!",
                invoiceDto
        ));
    }
}
