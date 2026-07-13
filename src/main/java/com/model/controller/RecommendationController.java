package com.model.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.model.entity.Recommendation;
import com.model.service.RecommendationService;

@RestController
@RequestMapping("/api/recommendation")
@CrossOrigin(origins = "*")
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @PostMapping("/generate")
    public ResponseEntity<Recommendation> generateRecommendation(
            @RequestParam String skinType,
            @RequestParam String hairType,
            @RequestParam String acne,
            @RequestParam String hairFall) {

        Recommendation recommendation = recommendationService.generateRecommendation(
                skinType,
                hairType,
                acne,
                hairFall);

        return ResponseEntity.ok(recommendation);
    }
}