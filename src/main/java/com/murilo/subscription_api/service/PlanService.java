package com.murilo.subscription_api.service;

import com.murilo.subscription_api.model.Plan;
import com.murilo.subscription_api.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PlanService {

    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public List<Plan> findAll() {
        return planRepository.findAll();
    }

    public  Plan finById(String id) {
        Optional<Plan> plan = planRepository.findById(id);
        if(plan.isEmpty()) {
            throw new IllegalArgumentException("Plan not found");
        }
        return plan.get();
    }
}
