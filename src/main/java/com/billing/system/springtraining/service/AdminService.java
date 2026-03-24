package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.UserDto;

import java.util.List;

public interface AdminService {
    List<UserDto> getAllUser();
    List<UserDto> searchUserByFullName(String keyword);
}
