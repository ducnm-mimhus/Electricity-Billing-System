package com.billing.system.springtraining.dto;

import com.billing.system.springtraining.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterUserDto {
    private String userName;
    private String password;
    private String fullName;
    @Builder.Default
    private UserRole role = UserRole.USER;
}
