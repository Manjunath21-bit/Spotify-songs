package com.example.springapp.controller;

import com.example.springapp.model.User;
import com.example.springapp.model.Song;
import com.example.springapp.service.UserService;
import com.example.springapp.service.SongService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final SongService songService;

    public UserController(UserService userService, SongService songService) {
        this.userService = userService;
        this.songService = songService;
    }

    // ✅ Get all users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // ✅ Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Create new user
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userService.createUser(user);
        return ResponseEntity.ok(savedUser);
    }

    // ✅ Register new user (signup) - Simplified
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            // Validate required fields
            if (user.getFirstName() == null || user.getFirstName().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("First name is required");
            }
            if (user.getLastName() == null || user.getLastName().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Last name is required");
            }
            if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Email is required");
            }
            if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Password is required");
            }

            // Set default values for standard registration
            user.setSubscriptionType("Free");
            user.setDateJoined(java.time.LocalDate.now());

            // Create full name
            user.setName(user.getFirstName() + " " + user.getLastName());

            User savedUser = userService.createUser(user);
            return ResponseEntity.ok(savedUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }

    // ✅ Update user
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    // ✅ Delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully!");
    }

    // ✅ Get a user's liked songs
    @GetMapping("/{id}/likes")
    public ResponseEntity<List<Song>> getUserLikes(@PathVariable("id") Long userId) {
        return ResponseEntity.ok(songService.getLikedSongs(userId));
    }

    // ✅ Update user profile picture
    @PutMapping("/{id}/profile-picture")
    public ResponseEntity<User> updateProfilePicture(@PathVariable Long id, @RequestBody Map<String, String> request) {
        try {
            String profilePicture = request.get("profilePicture");
            if (profilePicture == null || profilePicture.trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            
            User updatedUser = userService.updateProfilePicture(id, profilePicture);
            return ResponseEntity.ok(updatedUser);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
