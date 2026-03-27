package com.billing.system.springtraining.controller;

import com.billing.system.springtraining.dto.ApiResponseDto;
import com.billing.system.springtraining.dto.RegisterUserDto;
import com.billing.system.springtraining.dto.PaymentLogDto;
import com.billing.system.springtraining.dto.UserDto;
import com.billing.system.springtraining.service.InvoiceService;
import com.billing.system.springtraining.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final InvoiceService invoiceService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<UserDto>> getCurrent(@PathVariable Long id) {
        UserDto current = userService.getCurrentUser(id);
        return ResponseEntity.ok(new ApiResponseDto<>(200, "Successfully", current));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponseDto<String>> register(@RequestBody RegisterUserDto registerUserDto) {
        userService.registerUser(registerUserDto);
        return ResponseEntity.ok(new ApiResponseDto<>(201, "Register Successfully", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<String>> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(new ApiResponseDto<>(204, "Delete Successfully", null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<String>> update(@PathVariable Long id, @RequestBody RegisterUserDto registerUserDto) {
        userService.updateUser(id, registerUserDto);
        return ResponseEntity.ok(new ApiResponseDto<>(200, "Update Successfully", null));
    }

    @GetMapping("/invoice/history/{id}")
    public ResponseEntity<ApiResponseDto<List<PaymentLogDto>>> getInvoiceHistory(@PathVariable Long id) {
        List<PaymentLogDto> invoiceHistory = invoiceService.getInvoiceHistoryByUserId(id);
        return ResponseEntity.ok(new ApiResponseDto<>(
                200,
                "All invoice history!",
                invoiceHistory
        ));
    }
}
