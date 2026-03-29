package com.murilo.subscription_api.repository;

import com.murilo.subscription_api.model.Subscription;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class SubscriptionRepository {

    private List<Subscription> subscriptions = new ArrayList<>();

    public Subscription save(Subscription subscription) {
        subscriptions.add(subscription);
        return subscription;
    }

    public List<Subscription> findAll() {
        return subscriptions;
    }

    public Optional<Subscription> findById(String id) {
        for (Subscription subscription : subscriptions) {
            if (subscription.getId().equals(id)) {
                return Optional.of(subscription);
            }
        }
        return Optional.empty();
    }
}
