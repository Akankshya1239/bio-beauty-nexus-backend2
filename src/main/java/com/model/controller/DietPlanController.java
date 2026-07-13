package com.model.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.model.dto.DietPlanRequest;
import com.model.entity.DietPlan;
import com.model.service.DietPlanService;

@RestController
@RequestMapping("/api/diet")
@CrossOrigin(origins = "*")
public class DietPlanController {

    @Autowired
    private DietPlanService dietPlanService;

    @PostMapping("/generate")
    public ResponseEntity<DietPlan> generateDietPlan(
            @RequestBody DietPlanRequest request) {

        DietPlan dietPlan = dietPlanService.generateDietPlan(request);

        return ResponseEntity.ok(dietPlan);
    }
}