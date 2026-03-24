package com.billing.system.springtraining.controller;

import com.billing.system.springtraining.dto.ApiResponseDto;
import com.billing.system.springtraining.dto.RegisterUserDto;
import com.billing.system.springtraining.dto.UserDto;
import com.billing.system.springtraining.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<UserDto>> getCurrent(@PathVariable Long id) {
        UserDto current = userService.getCurrentUser(id);
        return ResponseEntity.ok(new ApiResponseDto<>(200, "Successfully", current));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponseDto<String>> register(@RequestBody RegisterUserDto registerUserDto) {
        userService.registerUser(registerUserDto);
        return ResponseEntity.ok(new ApiResponseDto<>(201, "Register Successfully", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<String>> delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(new ApiResponseDto<>(204, "Delete Successfully", null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<String>> update(@PathVariable Long id, @RequestBody RegisterUserDto registerUserDto) {
        userService.updateUser(id, registerUserDto);
        return ResponseEntity.ok(new ApiResponseDto<>(200, "Update Successfully", null));
    }
}
