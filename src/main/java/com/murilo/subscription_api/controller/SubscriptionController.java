package com.murilo.subscription_api.controller;

import com.murilo.subscription_api.model.Subscription;
import com.murilo.subscription_api.service.SubscriptionService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/subscription")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/{userId}/{planId}")
    public Subscription subscribe (@PathVariable String userId, @PathVariable String planId) {
        return subscriptionService.subscribe(userId, planId);
    }

    @DeleteMapping("/{userId}")
    public void cancelSubscribe (@PathVariable String userId) {
        subscriptionService.cancel(userId);

    }
}
