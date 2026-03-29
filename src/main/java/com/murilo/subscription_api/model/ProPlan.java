package com.murilo.subscription_api.model;

public class ProPlan extends Plan {

    public ProPlan() {
        super("ProPlan", 59.99, 60);
    }

    @Override
    public double getPrice() {
        return getBasePrice() * 0.90;
    }
}
