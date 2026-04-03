package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.request.AuthenticationRequestDto;
import com.billing.system.springtraining.dto.response.AuthenticationResponseDto;

public interface AuthenticationService {
    AuthenticationResponseDto authenticate(AuthenticationRequestDto authenticationRequestDto);
}
