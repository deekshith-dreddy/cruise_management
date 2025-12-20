
package com.booking.cruise.service;

import com.booking.cruise.entity.Role;
import com.booking.cruise.entity.User;
import com.booking.cruise.respository.UserRepository;
import com.booking.cruise.dto.RegisterUserDto;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Registration (Plain text password)
    public void register(RegisterUserDto dto) {

        // Username already exists?
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        // Email already exists?
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        // Password & confirmPassword match?
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match");
        }

        // Create new user object
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());    // plain password (your choice)

        // Convert role string to ENUM
        Role role = Role.valueOf(dto.getRole());
        user.setRole(role);

        // Save to DB
        userRepository.save(user);
    }

    // Login check (plain text)
//    public boolean login(String username, String password) {
//
//        return userRepository.findByUsername(username)
//                .map(user -> user.getPassword().equals(password))
//                .orElse(false);
//    }
    
    
// // Update the method signature to include role
    public boolean login(String username, String password, String selectedRole) {
        return userRepository.findByUsername(username)
                .map(user -> {
                    // 1. Check if password matches
                    boolean passwordMatch = user.getPassword().equals(password);
                    
                    // 2. Check if the database role matches the dropdown role
                    // .name() converts the Enum to "CUSTOMER", "ADMIN", etc.
                    boolean roleMatch = user.getRole().name().equals(selectedRole);
                    
                    return passwordMatch && roleMatch;
                })
                .orElse(false);
    }
    
    
//    public void login(String username, String password, String role) {
//        User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new RuntimeException("Username does not exist."));
//
//        if (!user.getPassword().equals(password)) {
//            throw new RuntimeException("Incorrect password. Please try again.");
//        }
//
//        if (!user.getRole().name().equals(role)) {
//            throw new RuntimeException("Role mismatch. You are registered as " + user.getRole());
//        }
//    }
    

}
