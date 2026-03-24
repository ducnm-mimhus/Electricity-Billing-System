package com.billing.system.springtraining.controller;

import com.billing.system.springtraining.dto.ApiResponseDto;
import com.billing.system.springtraining.dto.UserDto;
import com.billing.system.springtraining.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<ApiResponseDto<List<UserDto>>> getAll() {
        List<UserDto> users = adminService.getAllUser();
        return ResponseEntity.ok(new ApiResponseDto<>(200, "Successfully", users));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponseDto<List<UserDto>>> search(@RequestParam("keyword") String keyword) {
        System.out.println("(Controller) Keyword: " + keyword);
        List<UserDto> result = adminService.searchUserByFullName(keyword);
        return ResponseEntity.ok(new ApiResponseDto<>(200, "Successfully", result));
    }
}
