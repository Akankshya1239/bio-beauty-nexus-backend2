package com.model.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.model.entity.SkinAnalysis;
import com.model.service.SkinAnalysisService;

@RestController
@RequestMapping("/api/skin")
@CrossOrigin(origins = "*")
public class SkinAnalysisController {

    @Autowired
    private SkinAnalysisService skinAnalysisService;

    // Analyze Skin API
    @PostMapping("/analyze")
    public ResponseEntity<SkinAnalysis> analyzeSkin(@RequestParam String imagePath) {

        SkinAnalysis analysis = skinAnalysisService.analyzeSkin(imagePath);

        return ResponseEntity.ok(analysis);
    }
}