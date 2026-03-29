package com.murilo.subscription_api.model;

import java.time.LocalDate;
import java.util.UUID;

public class Subscription {

    private String id;
    private LocalDate startDate;
    private LocalDate endDate;
    private Plan plan;

    public Subscription(Plan plan, LocalDate startDate) {
        this.id = UUID.randomUUID().toString();
        this.startDate = startDate;
        this.endDate = startDate.plusDays(plan.getDurationInDays());
        this.plan = plan;
    }

    public String getId() {
        return id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Plan getPlan() {
        return plan;
    }

    public void setPlan(Plan plan) {
        this.plan = plan;
    }
}
