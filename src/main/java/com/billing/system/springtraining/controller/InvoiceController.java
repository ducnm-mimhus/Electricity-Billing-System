package com.billing.system.springtraining.controller;

import com.billing.system.springtraining.dto.response.ApiResponseDto;
import com.billing.system.springtraining.dto.response.InvoiceDto;
import com.billing.system.springtraining.dto.request.InvoiceRequestDto;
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
    public ResponseEntity<ApiResponseDto<InvoiceDto>> create(@RequestBody InvoiceRequestDto invoiceRequestDto) {
        InvoiceDto invoiceDto = invoiceService.createInvoice(invoiceRequestDto.getUserId(), invoiceRequestDto.getNewIndex());
        System.out.printf("User ID: %d, new index: %f", invoiceRequestDto.getUserId(), invoiceRequestDto.getNewIndex());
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

    @PatchMapping("/status/{id}")
    public ResponseEntity<ApiResponseDto<InvoiceDto>> updateStatus(@PathVariable Long id) {
        InvoiceDto invoiceDto = invoiceService.updateInvoiceStatusByUserId(id);
        return ResponseEntity.ok(new ApiResponseDto<>(
                204,
                "Invoice status updated to PAID!",
                invoiceDto
        ));
    }
}
