package com.example.servicerequestmanagement.controller;

import com.example.servicerequestmanagement.dto.response.UserResponseDto;
import com.example.servicerequestmanagement.entity.Role;
import com.example.servicerequestmanagement.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/employees")
    public ResponseEntity<List<UserResponseDto>> getEmployees() {
        return ResponseEntity.ok(userService.getEmployees());
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<UserResponseDto> updateRole(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Role role = Role.valueOf(body.get("role"));
        return ResponseEntity.ok(userService.updateRole(id, role));
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<UserResponseDto> updateActive(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        return ResponseEntity.ok(userService.updateActive(id, body.get("active")));
    }
}
