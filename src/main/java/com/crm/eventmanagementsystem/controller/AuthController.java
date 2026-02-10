package com.crm.eventmanagementsystem.controller;


import com.crm.eventmanagementsystem.dto.request.LoginRequestDTO;
import com.crm.eventmanagementsystem.dto.request.UserRegisterRequestDTO;
import com.crm.eventmanagementsystem.dto.response.UserResponseDTO;
import com.crm.eventmanagementsystem.payload.ApiResponse;
import com.crm.eventmanagementsystem.service.CustomUserDetailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final CustomUserDetailService userService;

    public AuthController(CustomUserDetailService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponseDTO>> register(
            @Valid @RequestBody UserRegisterRequestDTO dto) {

        return ResponseEntity.ok(
                new ApiResponse<>(true, "User registered", userService.register(dto))
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(
            @Valid @RequestBody LoginRequestDTO dto) {

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Login successful", userService.login(dto))
        );
    }
}

