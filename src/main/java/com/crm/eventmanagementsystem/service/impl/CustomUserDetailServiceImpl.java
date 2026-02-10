package com.crm.eventmanagementsystem.service.impl;

import com.crm.eventmanagementsystem.config.JwtUtil;
import com.crm.eventmanagementsystem.dto.request.LoginRequestDTO;
import com.crm.eventmanagementsystem.dto.request.UserRegisterRequestDTO;
import com.crm.eventmanagementsystem.dto.response.UserResponseDTO;
import com.crm.eventmanagementsystem.model.User;
import com.crm.eventmanagementsystem.repository.UserRepository;
import com.crm.eventmanagementsystem.service.CustomUserDetailService;
import jakarta.validation.Valid;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailServiceImpl implements CustomUserDetailService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public CustomUserDetailServiceImpl(UserRepository userRepository,
                                       PasswordEncoder passwordEncoder,
                                       JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public UserResponseDTO register(UserRegisterRequestDTO dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole("ROLE_USER");

        User saved = userRepository.save(user);

        return UserResponseDTO.builder()
                .id(saved.getId())
                .email(saved.getEmail())
                .role(saved.getRole())
                .build();
    }

    @Override
    public String login(LoginRequestDTO dto) {
        User user = userRepository.findByEmail(dto.getEmail());

        if (user != null &&
                passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            return jwtUtil.generateToken(user.getEmail());
        }

        throw new RuntimeException("Invalid credentials");
    }


    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username);

        if (user == null) {
            throw new UsernameNotFoundException(
                    "User not found with email: " + username
            );
        }

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority(user.getRole()))
        );
    }
}
