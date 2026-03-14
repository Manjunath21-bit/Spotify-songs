package com.example.springapp.service;

import com.example.springapp.model.Subscription;
import com.example.springapp.model.User;
import com.example.springapp.repository.SubscriptionRepository;
import com.example.springapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository, UserRepository userRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
    }

    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }

    public Optional<Subscription> getSubscriptionById(Long id) {
        return subscriptionRepository.findById(id);
    }

    public Subscription createSubscription(Subscription subscription) {
        // If you use @ManyToOne User user in Subscription:
        if (subscription.getUser() == null || subscription.getUser().getUserId() == null) {
            throw new IllegalArgumentException("Subscription must include existing user with ID");
        }

        Long userId = subscription.getUser().getUserId(); // if your User id getter is different, change this
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        subscription.setUser(user); // attach managed entity
        return subscriptionRepository.save(subscription);
    }

    public Subscription updateSubscription(Long id, Subscription payload) {
        Subscription existing = subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        if (payload.getPlanType() != null) existing.setPlanType(payload.getPlanType());
        if (payload.getStartDate() != null) existing.setStartDate(payload.getStartDate());
        if (payload.getEndDate() != null) existing.setEndDate(payload.getEndDate());
        if (payload.getPaymentStatus() != null) existing.setPaymentStatus(payload.getPaymentStatus());

        // If updating user link:
        if (payload.getUser() != null && payload.getUser().getUserId() != null) {
            Long newUserId = payload.getUser().getUserId();
            User user = userRepository.findById(newUserId)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + newUserId));
            existing.setUser(user);
        }

        return subscriptionRepository.save(existing);
    }

    public void deleteSubscription(Long id) {
        subscriptionRepository.deleteById(id);
    }
}
