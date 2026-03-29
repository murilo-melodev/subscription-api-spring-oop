package com.murilo.subscription_api.model;

import java.util.UUID;

public class User {
    private String id;
    private Integer age;
    private String name;
    private Subscription subscription;

    public User(String name, Integer age) {
        this.name = name;
        this.age = age;
        this.id = UUID.randomUUID().toString();
    }
    public User() {}

    public String getId() {
        return id;
    }

    public Subscription getSubscription() {
        return subscription;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }
}
