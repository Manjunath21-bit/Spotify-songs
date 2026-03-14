package com.example.springapp.controller;

import com.example.springapp.model.User;
import com.example.springapp.service.UserService;
import com.example.springapp.dto.LoginResponse;
import com.example.springapp.util.PasswordUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;
    private final PasswordUtil passwordUtil;

    public AuthController(UserService userService, PasswordUtil passwordUtil) {
        this.userService = userService;
        this.passwordUtil = passwordUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        try {
            // Validate input
            if (loginRequest.getEmail() == null || loginRequest.getEmail().trim().isEmpty()) {
                LoginResponse response = new LoginResponse(false, "Email is required", null);
                return ResponseEntity.badRequest().body(response);
            }
            
            if (loginRequest.getPassword() == null || loginRequest.getPassword().trim().isEmpty()) {
                LoginResponse response = new LoginResponse(false, "Password is required", null);
                return ResponseEntity.badRequest().body(response);
            }
            
            // Find user by email
            Optional<User> userOpt = userService.findByEmail(loginRequest.getEmail());
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                
                // Verify password using hashed password
                if (passwordUtil.verifyPassword(loginRequest.getPassword(), user.getPassword())) {
                    // Remove password from response for security
                    user.setPassword(null);
                    
                    // Create response with token
                    String token = "dummy-jwt-token-" + user.getUserId(); // TODO: Implement proper JWT
                    LoginResponse response = new LoginResponse(true, "Login successful", user, token);
                    
                    return ResponseEntity.ok(response);
                } else {
                    LoginResponse response = new LoginResponse(false, "Invalid password", null);
                    return ResponseEntity.status(401).body(response);
                }
            } else {
                LoginResponse response = new LoginResponse(false, "User not found", null);
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            LoginResponse response = new LoginResponse(false, "Login failed: " + e.getMessage(), null);
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Validate required fields
            if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Email is required");
                return ResponseEntity.badRequest().body(response);
            }
            
            if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
                response.put("success", false);
                response.put("message", "Password is required");
                return ResponseEntity.badRequest().body(response);
            }
            
            // Validate password strength
            String passwordError = passwordUtil.getPasswordValidationError(user.getPassword());
            if (passwordError != null) {
                response.put("success", false);
                response.put("message", passwordError);
                return ResponseEntity.badRequest().body(response);
            }
            
            // Check if user already exists
            if (userService.findByEmail(user.getEmail()).isPresent()) {
                response.put("success", false);
                response.put("message", "User with this email already exists");
                return ResponseEntity.status(409).body(response);
            }
            
            // Hash password before saving
            String hashedPassword = passwordUtil.hashPassword(user.getPassword());
            user.setPassword(hashedPassword);
            
            // Set default values for simplified registration
            user.setSubscriptionType("Free");
            user.setDateJoined(java.time.LocalDate.now());
            user.setUserType("user"); // Default user type
            
            // Create full name if not provided
            if (user.getName() == null || user.getName().trim().isEmpty()) {
                user.setName(user.getFirstName() + " " + user.getLastName());
            }
            
            // Create user
            User savedUser = userService.createUser(user);
            savedUser.setPassword(null); // Remove password from response
            
            response.put("success", true);
            response.put("user", savedUser);
            response.put("message", "Registration successful");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Registration failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // Inner class for login request
    public static class LoginRequest {
        private String email;
        private String password;

        public LoginRequest() {}

        public LoginRequest(String email, String password) {
            this.email = email;
            this.password = password;
        }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
