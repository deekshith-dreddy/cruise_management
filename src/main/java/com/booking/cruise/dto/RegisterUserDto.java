package com.booking.cruise.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * DTO used for user registration (form input).
 * Validates username, email, password strength, role, and confirm password.
 */
public class RegisterUserDto {

    @NotBlank
    @Size(min = 3, max = 50, message = "Username must be 3-50 characters")
    private String username;

    @NotBlank
    @Email(message = "Invalid email")
    @Size(max = 100)
    private String email;

    @NotBlank
    @Size(min = 8, max = 64, message = "Password must be 8-64 characters")
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).+$",
        message = "Password must contain upper, lower, and a digit"
    )
    private String password;

    @NotBlank(message = "Confirm password is required: please")
    private String confirmPassword;

    @NotBlank(message = "Role is required")
    @Pattern(regexp = "ADMIN|CRUISE_MANAGER|CUSTOMER", message = "Invalid role")
    private String role;

    // Getters & Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
