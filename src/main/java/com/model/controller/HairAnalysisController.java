package com.model.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.model.dto.HairQuestionnaireRequest;
import com.model.entity.HairAnalysis;
import com.model.service.HairAnalysisService;

@RestController
@RequestMapping("/api/hair")
@CrossOrigin(origins = "*")
public class HairAnalysisController {

    @Autowired
    private HairAnalysisService hairAnalysisService;

    @PostMapping("/analyze")
    public ResponseEntity<HairAnalysis> analyzeHair(
            @RequestBody HairQuestionnaireRequest request) {

        HairAnalysis analysis = hairAnalysisService.analyzeHair(request);

        return ResponseEntity.ok(analysis);
    }
}