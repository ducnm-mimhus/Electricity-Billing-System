package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.UserDto;
import com.billing.system.springtraining.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService{

    private final UserRepository userRepository;
    @Override
    public List<UserDto> getAllUser() {
        return userRepository.findAll().stream().map(
                user -> new UserDto(user.getFullName(), user.getRole())
        ).toList();
    }

    @Override
    public List<UserDto> searchUserByFullName(String keyword) {
        System.out.println("(Service) Keyword: " + keyword);
        return userRepository.findByFullNameContainingIgnoreCase(keyword)
                .stream().map(user -> new UserDto(user.getFullName(), user.getRole()))
                .toList();
    }
}
