package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.response.UserDto;
import com.billing.system.springtraining.mapper.UserDtoMapper;
import com.billing.system.springtraining.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService{

    private final UserRepository userRepository;
    private final UserDtoMapper userDtoMapper;

    @Override
    public List<UserDto> getAllUser() {
        return userRepository.findAll().stream().map(
                userDtoMapper::mapUserToDto
        ).toList();
    }

    @Override
    public List<UserDto> searchUserByFullName(String keyword) {
        System.out.println("(Service) Keyword: " + keyword);
        return userRepository.findByFullNameContainingIgnoreCase(keyword)
                .stream().map(userDtoMapper::mapUserToDto)
                .toList();
    }
}
