package com.murilo.subscription_api.controller;

import com.murilo.subscription_api.model.Plan;
import com.murilo.subscription_api.service.PlanService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public List<Plan> listAll() {
        return planService.findAll();
    }

    @GetMapping("/{id}")
    public Plan findById(@PathVariable String id) {
        return planService.finById(id);
    }





}
