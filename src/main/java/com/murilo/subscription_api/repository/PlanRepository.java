package com.murilo.subscription_api.repository;

import com.murilo.subscription_api.model.BasicPlan;
import com.murilo.subscription_api.model.EnterprisePlan;
import com.murilo.subscription_api.model.Plan;
import com.murilo.subscription_api.model.ProPlan;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class PlanRepository {

    private List<Plan> plans = new ArrayList<>();

    public PlanRepository() {
        plans.add(new BasicPlan());
        plans.add(new ProPlan());
        plans.add(new EnterprisePlan());
    }

    public List<Plan> findAll() {
        return plans;
    }

    public Optional<Plan> findById(String id) {
        for (Plan plan : plans) {
            if (plan.getId().equals(id)) {
                return Optional.of(plan);
            }
        }
        return Optional.empty();
    }

}
