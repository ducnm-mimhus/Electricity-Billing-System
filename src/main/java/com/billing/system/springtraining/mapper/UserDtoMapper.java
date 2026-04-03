package com.billing.system.springtraining.mapper;

import com.billing.system.springtraining.dto.response.UserDto;
import com.billing.system.springtraining.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class UserDtoMapper {

    public UserDto mapUserToDto(User user) {
        return  UserDto.builder()
                .userId(user.getId())
                .fullName(user.getFullName())
                .role(user.getRole())
                .build();
    }
}
