package com.example.servicerequestmanagement.service;

import com.example.servicerequestmanagement.dto.request.LoginRequestDto;
import com.example.servicerequestmanagement.dto.request.RegisterRequestDto;
import com.example.servicerequestmanagement.dto.response.AuthResponseDto;
import com.example.servicerequestmanagement.entity.Role;
import com.example.servicerequestmanagement.entity.User;
import com.example.servicerequestmanagement.exception.BadRequestException;
import com.example.servicerequestmanagement.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final DtoMapper dtoMapper;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, DtoMapper dtoMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.dtoMapper = dtoMapper;
    }

    public AuthResponseDto register(RegisterRequestDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BadRequestException("Email is already registered");
        }
        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.EMPLOYEE);
        user.setActive(true);
        User savedUser = userRepository.save(user);
        return new AuthResponseDto("User registered successfully", dtoMapper.toUserResponse(savedUser));
    }

    public AuthResponseDto login(LoginRequestDto dto) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new BadRequestException("User not found"));
        return new AuthResponseDto("Login successful. Use HTTP Basic for authenticated requests.", dtoMapper.toUserResponse(user));
    }
}
