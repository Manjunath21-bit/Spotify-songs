package com.example.springapp.controller;

import com.example.springapp.model.User;
import com.example.springapp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:64076", "http://localhost:58328"})
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/init-data")
    public ResponseEntity<Map<String, Object>> initializeData() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Create admin user
            User adminUser = new User();
            adminUser.setName("Admin User");
            adminUser.setEmail("admin@spotify.com");
            adminUser.setPassword("admin123");
            adminUser.setProfilePicture("👤");
            adminUser.setSubscriptionType("Premium");
            adminUser.setDateJoined(LocalDate.now());
            userService.createUser(adminUser);

            // Create regular user
            User regularUser = new User();
            regularUser.setName("Regular User");
            regularUser.setEmail("user@example.com");
            regularUser.setPassword("user123");
            regularUser.setProfilePicture("👤");
            regularUser.setSubscriptionType("Free");
            regularUser.setDateJoined(LocalDate.now());
            userService.createUser(regularUser);

            response.put("success", true);
            response.put("message", "Sample users created successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to initialize data: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    // Admin Profile Management Endpoints
    @PutMapping("/{adminId}/profile")
    public ResponseEntity<Map<String, Object>> updateAdminProfile(@PathVariable Long adminId, @RequestBody Map<String, Object> profileData) {
        Map<String, Object> response = new HashMap<>();
        try {
            Optional<User> adminUser = userService.getUserById(adminId);
            if (adminUser.isPresent()) {
                User admin = adminUser.get();
                
                // Update profile fields
                if (profileData.containsKey("firstName")) {
                    admin.setFirstName((String) profileData.get("firstName"));
                }
                if (profileData.containsKey("lastName")) {
                    admin.setLastName((String) profileData.get("lastName"));
                }
                if (profileData.containsKey("bio")) {
                    admin.setBio((String) profileData.get("bio"));
                }
                if (profileData.containsKey("phoneNumber")) {
                    admin.setPhoneNumber((String) profileData.get("phoneNumber"));
                }
                if (profileData.containsKey("country")) {
                    admin.setCountry((String) profileData.get("country"));
                }
                if (profileData.containsKey("city")) {
                    admin.setCity((String) profileData.get("city"));
                }
                if (profileData.containsKey("website")) {
                    admin.setWebsite((String) profileData.get("website"));
                }
                
                // Update name
                admin.setName(admin.getFirstName() + " " + admin.getLastName());
                
                User updatedAdmin = userService.updateUser(adminId, admin);
                updatedAdmin.setPassword(null); // Don't return password
                
                response.put("success", true);
                response.put("message", "Profile updated successfully");
                response.put("admin", updatedAdmin);
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Admin not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to update profile: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping("/{adminId}/change-password")
    public ResponseEntity<Map<String, Object>> changeAdminPassword(@PathVariable Long adminId, @RequestBody Map<String, String> passwordData) {
        Map<String, Object> response = new HashMap<>();
        try {
            String currentPassword = passwordData.get("currentPassword");
            String newPassword = passwordData.get("newPassword");
            
            if (currentPassword == null || newPassword == null) {
                response.put("success", false);
                response.put("message", "Current password and new password are required");
                return ResponseEntity.badRequest().body(response);
            }
            
            Optional<User> adminUser = userService.getUserById(adminId);
            if (adminUser.isPresent()) {
                User admin = adminUser.get();
                
                // Verify current password (in production, use proper password hashing)
                if (admin.getPassword().equals(currentPassword)) {
                    admin.setPassword(newPassword);
                    userService.updateUser(adminId, admin);
                    
                    response.put("success", true);
                    response.put("message", "Password changed successfully");
                    return ResponseEntity.ok(response);
                } else {
                    response.put("success", false);
                    response.put("message", "Current password is incorrect");
                    return ResponseEntity.status(401).body(response);
                }
            } else {
                response.put("success", false);
                response.put("message", "Admin not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to change password: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/system-settings")
    public ResponseEntity<Map<String, Object>> getSystemSettings() {
        Map<String, Object> response = new HashMap<>();
        try {
            Map<String, Object> settings = new HashMap<>();
            settings.put("platformName", "Music Platform");
            settings.put("maxFileSize", "50MB");
            settings.put("allowedFileTypes", new String[]{"mp3", "wav", "flac", "m4a", "ogg"});
            settings.put("userRegistrationEnabled", true);
            settings.put("emailNotificationsEnabled", true);
            settings.put("maintenanceMode", false);
            settings.put("apiRateLimit", 1000);
            settings.put("sessionTimeout", 30);
            
            response.put("success", true);
            response.put("settings", settings);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to get system settings: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PutMapping("/system-settings")
    public ResponseEntity<Map<String, Object>> updateSystemSettings(@RequestBody Map<String, Object> settings) {
        Map<String, Object> response = new HashMap<>();
        try {
            response.put("success", true);
            response.put("message", "System settings updated successfully");
            response.put("settings", settings);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to update system settings: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/audit-logs")
    public ResponseEntity<Map<String, Object>> getAuditLogs(@RequestParam(required = false) String dateRange,
                                                           @RequestParam(required = false) String actionType,
                                                           @RequestParam(required = false) Long userId) {
        Map<String, Object> response = new HashMap<>();
        try {
            var auditLogs = new java.util.ArrayList<Map<String, Object>>();
            
            Map<String, Object> log1 = new HashMap<>();
            log1.put("id", 1);
            log1.put("userId", 1);
            log1.put("action", "LOGIN");
            log1.put("description", "Admin logged in");
            log1.put("timestamp", java.time.LocalDateTime.now().minusHours(2));
            log1.put("ipAddress", "192.168.1.100");
            auditLogs.add(log1);
            
            Map<String, Object> log2 = new HashMap<>();
            log2.put("id", 2);
            log2.put("userId", 1);
            log2.put("action", "USER_CREATED");
            log2.put("description", "New user account created");
            log2.put("timestamp", java.time.LocalDateTime.now().minusHours(5));
            log2.put("ipAddress", "192.168.1.100");
            auditLogs.add(log2);
            
            response.put("success", true);
            response.put("logs", auditLogs);
            response.put("total", auditLogs.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Failed to get audit logs: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}



