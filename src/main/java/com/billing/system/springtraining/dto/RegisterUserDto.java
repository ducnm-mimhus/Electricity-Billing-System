package com.billing.system.springtraining.dto;

import com.billing.system.springtraining.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserDto {
    private String userName;
    private String password;
    private String fullName;
    private UserRole role = UserRole.USER;
}
