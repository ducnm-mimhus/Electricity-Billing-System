package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.request.RegisterRequestDto;
import com.billing.system.springtraining.dto.response.UserDto;
import com.billing.system.springtraining.entity.User;
import com.billing.system.springtraining.mapper.UserDtoMapper;
import com.billing.system.springtraining.repository.UserRepository;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserDtoMapper userDtoMapper;

    @Override
    public UserDto getCurrentUser(Long id) {
        return userRepository.findById(id).map(userDtoMapper::mapUserToDto).
                orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    @Override
    public void registerUser(RegisterRequestDto registerRequestDto) {
        if (userRepository.existsByUserName(registerRequestDto.getUserName())) {
            throw new ValidationException("Existed user name!");
        }

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        String hashedPassword = passwordEncoder.encode(registerRequestDto.getPassword());

        User newUser = new User();
        newUser.setUserName(registerRequestDto.getUserName());
        newUser.setPassword(hashedPassword);
        newUser.setFullName(registerRequestDto.getFullName());
        newUser.setRole(registerRequestDto.getRole());

        userRepository.save(newUser);
    }

    @Override
    public void updateUser(Long id, RegisterRequestDto registerRequestDto) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with this ID!"));
        user.setFullName(registerRequestDto.getFullName());
        if (registerRequestDto.getPassword() != null) {
            user.setPassword(registerRequestDto.getPassword());
        }
        userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)){
            throw new RuntimeException("User not found with this ID!");
        }
        userRepository.deleteById(id);
    }
}
