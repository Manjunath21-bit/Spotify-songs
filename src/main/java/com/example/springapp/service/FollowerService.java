package com.example.springapp.service;

import com.example.springapp.model.Follower;
import com.example.springapp.repository.FollowerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FollowerService {

    private final FollowerRepository followerRepository;

    public FollowerService(FollowerRepository followerRepository) {
        this.followerRepository = followerRepository;
    }

    public List<Follower> getAllFollowers() {
        return followerRepository.findAll();
    }

    public Optional<Follower> getFollowerById(Long id) {
        return followerRepository.findById(id);
    }

    public Follower addFollower(Follower follower) {
        return followerRepository.save(follower);
    }

    public Follower updateFollower(Long id, Follower followerDetails) {
        return followerRepository.findById(id).map(follower -> {
            follower.setFollowerId(followerDetails.getFollowerId());
            follower.setFollowingId(followerDetails.getFollowingId());
            follower.setFollowedAt(followerDetails.getFollowedAt());
            return followerRepository.save(follower);
        }).orElseThrow(() -> new RuntimeException("Follower not found with id " + id));
    }

    public void deleteFollower(Long id) {
        followerRepository.deleteById(id);
    }
}
