package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.request.AuthenticationRequestDto;
import com.billing.system.springtraining.dto.response.AuthenticationResponseDto;
import com.billing.system.springtraining.entity.User;
import com.billing.system.springtraining.enums.UserRole;
import com.billing.system.springtraining.mapper.UserDtoMapper;
import com.billing.system.springtraining.repository.UserRepository;
import com.billing.system.springtraining.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService{

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final UserDtoMapper userDtoMapper;

    @Override
    public AuthenticationResponseDto authenticate(AuthenticationRequestDto request) {
        User user = userRepository.findByUserName(request.getUserName())
                .orElseThrow(() -> new RuntimeException("User not existed!"));

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        boolean isMatched =  passwordEncoder.matches(request.getPassword(), user.getPassword());

        System.out.println("isMatched = " + isMatched);

        if (!isMatched) {
            throw new RuntimeException("Login failed: Incorrect user name or password!");
        }

        String token = jwtUtils.generateToken(user.getUserName(), UserRole.USER, user.getId());

        return new AuthenticationResponseDto(userDtoMapper.mapUserToDto(user), token, true);
    }
}
