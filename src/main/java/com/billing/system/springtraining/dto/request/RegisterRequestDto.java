package com.billing.system.springtraining.dto.request;

import com.billing.system.springtraining.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDto {
    private String userName;
    private String password;
    private String fullName;
    @Builder.Default
    private UserRole role = UserRole.USER;
}
