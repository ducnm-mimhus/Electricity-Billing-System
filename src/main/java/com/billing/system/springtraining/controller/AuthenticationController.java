package com.billing.system.springtraining.controller;

import com.billing.system.springtraining.dto.request.AuthenticationRequestDto;
import com.billing.system.springtraining.dto.response.ApiResponseDto;
import com.billing.system.springtraining.dto.response.AuthenticationResponseDto;
import com.billing.system.springtraining.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponseDto<AuthenticationResponseDto>> login(@RequestBody AuthenticationRequestDto request) {
        AuthenticationResponseDto authenticated = authenticationService.authenticate(request);
        return ResponseEntity.ok(new ApiResponseDto<>(
                200,
                "Login successfully",
                authenticated
        ));
    }
}
