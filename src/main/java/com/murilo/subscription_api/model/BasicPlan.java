package com.murilo.subscription_api.model;

public class BasicPlan extends Plan{

    public BasicPlan() {
        super("Basic", 29.99, 30);
    }

    @Override
    public double getPrice() {
        return getBasePrice();
    }
}
