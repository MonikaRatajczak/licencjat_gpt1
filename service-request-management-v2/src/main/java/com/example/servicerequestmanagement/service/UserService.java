package com.example.servicerequestmanagement.service;

import com.example.servicerequestmanagement.dto.response.UserResponseDto;
import com.example.servicerequestmanagement.entity.Role;
import com.example.servicerequestmanagement.entity.User;
import com.example.servicerequestmanagement.exception.ResourceNotFoundException;
import com.example.servicerequestmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final DtoMapper dtoMapper;

    public UserService(UserRepository userRepository, DtoMapper dtoMapper) {
        this.userRepository = userRepository;
        this.dtoMapper = dtoMapper;
    }

    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream().map(dtoMapper::toUserResponse).toList();
    }

    public List<UserResponseDto> getEmployees() {
        return userRepository.findByRole(Role.EMPLOYEE).stream().map(dtoMapper::toUserResponse).toList();
    }

    public User getUserEntityByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public User getUserEntityById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public UserResponseDto updateRole(Long id, Role role) {
        User user = getUserEntityById(id);
        user.setRole(role);
        return dtoMapper.toUserResponse(userRepository.save(user));
    }

    public UserResponseDto updateActive(Long id, Boolean active) {
        User user = getUserEntityById(id);
        user.setActive(active);
        return dtoMapper.toUserResponse(userRepository.save(user));
    }
}
