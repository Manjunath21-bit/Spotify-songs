package com.example.springapp.controller;

import com.example.springapp.model.Follower;
import com.example.springapp.service.FollowerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/followers")
public class FollowerController {

    private final FollowerService followerService;

    public FollowerController(FollowerService followerService) {
        this.followerService = followerService;
    }

    @GetMapping
    public List<Follower> getAllFollowers() {
        return followerService.getAllFollowers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Follower> getFollowerById(@PathVariable Long id) {
        return followerService.getFollowerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Follower addFollower(@RequestBody Follower follower) {
        return followerService.addFollower(follower);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Follower> updateFollower(@PathVariable Long id, @RequestBody Follower followerDetails) {
        try {
            return ResponseEntity.ok(followerService.updateFollower(id, followerDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFollower(@PathVariable Long id) {
        followerService.deleteFollower(id);
        return ResponseEntity.noContent().build();
    }
}
