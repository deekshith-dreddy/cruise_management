package com.booking.cruise.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import com.booking.cruise.service.AuthService;
import com.booking.cruise.*;
import com.booking.cruise.dto.LoginDto;
import com.booking.cruise.dto.RegisterUserDto;
import com.booking.cruise.entity.User;
import com.booking.cruise.respository.UserRepository;
@Controller
public class AuthController {
 
    private final AuthService authService;
    
    private final UserRepository userRepository;
 
    public AuthController(AuthService authService ,UserRepository userRepository) {
        this.authService = authService;
        this.userRepository=userRepository;
    }
 
    @GetMapping("/")
    public String home() {
        return "index";
    }
 
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new RegisterUserDto());
        return "register";
    }
 
//    @PostMapping("/register")
//    public String registerUser(@ModelAttribute("user") RegisterUserDto dto,
//                               Model model) {
//        authService.register(dto);
//        return "redirect:/login";
//    }
// 
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
 
//    @PostMapping("/login")
//    public String loginUser(@RequestParam String username,
//                            @RequestParam String password,
//                            Model model) {
// 
//        boolean success = authService.login(username, password);
// 
//        if (success) {
//            return "redirect:/";
//        }
// 
//        model.addAttribute("error", "Invalid credentials");
//        return "login";
//    }
//    
    
    
    
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") RegisterUserDto dto,
                               BindingResult result,
                               Model model) {
        // 1. Check for Validation Errors (e.g., @NotBlank, @Email in DTO)
        if (result.hasErrors()) {
            return "register"; 
        }

        try {
            authService.register(dto);
            // Pass a success flag to the login page
            return "redirect:/login?registered=true";
        } catch (RuntimeException e) {
            // 2. Catch Database Errors (e.g., Email already exists)
            model.addAttribute("registrationError", e.getMessage());
            return "register";
        }
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            @RequestParam String role, // Added role as per your previous logic
                            Model model,
                            HttpSession session) {
    	
        boolean success = authService.login(username, password,role);


        try {
            if (success) {
                // Store user in session if login is successful
                session.setAttribute("user", username);
                session.setAttribute("role",role);
                return "redirect:/";
            } else {
                model.addAttribute("error", "Incorrect password. Please try again.");
            }
        } catch (RuntimeException e) {
            // Catch "User not found" or other service-level exceptions
            model.addAttribute("error", e.getMessage());
        }

        return "login";
    }
    
    
    @GetMapping("/profile")
    public String viewProfile(HttpSession session, Model model) {
        String username = (String) session.getAttribute("user");
        if (username == null) return "redirect:/login";

        // We get the user from the DB to ensure data is fresh
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam String email, 
                                @RequestParam String phone, 
                                HttpSession session, 
                                Model model) {
        String username = (String) session.getAttribute("user");
        User user = userRepository.findByUsername(username).get();

        // Update the entity fields
        user.setEmail(email);
        user.setPhone(phone); // Ensure your User Entity has a 'phone' field!
        
        userRepository.save(user); // JPA handles the UPDATE automatically

        model.addAttribute("user", user);
        model.addAttribute("successMsg", "Profile updated successfully!");
        return "profile";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Destroy session
        return "redirect:/login";
    }
}
 