package com.example.servicerequestmanagement.init;

import com.example.servicerequestmanagement.entity.Role;
import com.example.servicerequestmanagement.entity.User;
import com.example.servicerequestmanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminDataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AdminSeedProperties properties;

    public AdminDataSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder, AdminSeedProperties properties) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.properties = properties;
    }

    @Override
    public void run(String... args) {
        if (userRepository.existsByEmail(properties.getEmail())) {
            return;
        }

        User admin = new User();
        admin.setFullName(properties.getFullName());
        admin.setEmail(properties.getEmail());
        admin.setPassword(passwordEncoder.encode(properties.getPassword()));
        admin.setRole(Role.ADMIN);
        admin.setActive(true);

        userRepository.save(admin);
    }
}
