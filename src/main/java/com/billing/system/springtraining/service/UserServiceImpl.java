package com.billing.system.springtraining.service;

import com.billing.system.springtraining.dto.RegisterUserDto;
import com.billing.system.springtraining.dto.UserDto;
import com.billing.system.springtraining.entity.User;
import com.billing.system.springtraining.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDto getCurrentUser(Long id) {
        return userRepository.findById(id).map(user -> new UserDto(user.getFullName(), user.getRole())).
                orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    @Override
    public void registerUser(RegisterUserDto registerUserDto) {
        User newUser = new User();
        newUser.setUserName(registerUserDto.getUserName());
        newUser.setPassword(registerUserDto.getPassword());
        newUser.setFullName(registerUserDto.getFullName());
        newUser.setRole(registerUserDto.getRole());

        userRepository.save(newUser);
    }

    @Override
    public void updateUser(Long id, RegisterUserDto registerUserDto) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with this ID!"));
        user.setFullName(registerUserDto.getFullName());
        if (registerUserDto.getPassword() != null) {
            user.setPassword(registerUserDto.getPassword());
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
