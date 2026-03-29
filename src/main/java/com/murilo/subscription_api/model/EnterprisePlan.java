package com.murilo.subscription_api.model;

public class EnterprisePlan extends Plan{

    public EnterprisePlan() {
        super("EnterprisePlan", 99.99, 365);
    }

    @Override
    public double getPrice() {
        return getBasePrice() * 0.80;
    }
}
