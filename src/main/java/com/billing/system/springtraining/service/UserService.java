package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.RegisterUserDto;
import com.billing.system.springtraining.dto.UserDto;

public interface UserService {
    UserDto getCurrentUser(Long id);
    void registerUser(RegisterUserDto registerUserDto);
    void updateUser(Long id, RegisterUserDto registerUserDto);
    void deleteUser(Long id);
}
