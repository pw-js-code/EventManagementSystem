package com.crm.eventmanagementsystem.service;

import com.crm.eventmanagementsystem.dto.request.LoginRequestDTO;
import com.crm.eventmanagementsystem.dto.request.UserRegisterRequestDTO;
import com.crm.eventmanagementsystem.dto.response.UserResponseDTO;
import jakarta.validation.Valid;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface CustomUserDetailService extends UserDetailsService {
    UserResponseDTO register(UserRegisterRequestDTO dto);
    String login(LoginRequestDTO dto);
}
