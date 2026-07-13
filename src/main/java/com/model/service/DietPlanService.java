package com.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.dto.DietPlanRequest;
import com.model.entity.DietPlan;
import com.model.repository.DietPlanRepository;

@Service
public class DietPlanService {

    @Autowired
    private DietPlanRepository dietPlanRepository;

    public DietPlan generateDietPlan(DietPlanRequest request) {

        DietPlan dietPlan = new DietPlan();

        dietPlan.setBreakfast("Oatmeal, Fruits, Almonds, Milk");
        dietPlan.setLunch("Brown Rice, Dal, Green Vegetables, Salad");
        dietPlan.setDinner("Grilled Paneer/Chicken, Soup, Vegetables");
        dietPlan.setSnacks("Nuts, Green Tea, Fruits");
        dietPlan.setWaterIntake("2.5 - 3 Litres per day");
        dietPlan.setVitamins("Vitamin C, Vitamin E, Biotin, Omega-3");
        dietPlan.setTips("Avoid junk food, sleep 7-8 hours, exercise daily.");

        return dietPlanRepository.save(dietPlan);
    }
}