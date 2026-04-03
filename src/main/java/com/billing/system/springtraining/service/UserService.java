package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.request.RegisterRequestDto;
import com.billing.system.springtraining.dto.response.UserDto;

public interface UserService {
    UserDto getCurrentUser(Long id);
    void registerUser(RegisterRequestDto registerRequestDto);
    void updateUser(Long id, RegisterRequestDto registerRequestDto);
    void deleteUser(Long id);
}
