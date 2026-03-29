package com.murilo.subscription_api.model;

import java.util.UUID;

public abstract class Plan implements Priceable{

    private String name;
    private double basePrice;
    private Integer durationInDays;
    private String id;

    public Plan(String name, double basePrice, Integer durationInDays) {
        this.name = name;
        this.basePrice = basePrice;
        this.durationInDays = durationInDays;
        this.id = UUID.randomUUID().toString();
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public Integer getDurationInDays() {
        return durationInDays;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void setDurationInDays(Integer durationInDays) {
        this.durationInDays = durationInDays;
    }

    public abstract double getPrice();
}
