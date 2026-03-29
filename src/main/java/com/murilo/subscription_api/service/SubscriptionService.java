package com.murilo.subscription_api.service;

import com.murilo.subscription_api.model.Plan;
import com.murilo.subscription_api.model.Subscription;
import com.murilo.subscription_api.model.User;
import com.murilo.subscription_api.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class SubscriptionService {

    private final UserService userService;
    private final PlanService planService;
    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService(UserService userService, PlanService planService,
                               SubscriptionRepository subscriptionRepository) {
        this.userService = userService;
        this.planService = planService;
        this.subscriptionRepository = subscriptionRepository;
    }

    public Subscription subscribe(String userId,  String planId) {
        Optional<User> user = userService.findById(userId);
        if(user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User foundUser = user.get();

        Plan foundPlan = planService.finById(planId);

        if(foundUser.getSubscription() != null) {
            throw new RuntimeException("Subscription already exists");
        }

        Subscription subscription = new Subscription(foundPlan, LocalDate.now());
        subscriptionRepository.save(subscription);

        foundUser.setSubscription(subscription);
        return subscription;
    }

    public void cancel(String userId) {
        Optional<User> user = userService.findById(userId);
        if(user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User foundUser = user.get();
        if(foundUser.getSubscription() == null) {
            throw new RuntimeException("Subscription is null");
        }
        foundUser.setSubscription(null);
    }
}
