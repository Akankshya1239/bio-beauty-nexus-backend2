package com.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.dto.HairQuestionnaireRequest;
import com.model.entity.HairAnalysis;
import com.model.repository.HairAnalysisRepository;

@Service
public class HairAnalysisService {

    @Autowired
    private HairAnalysisRepository hairAnalysisRepository;

    // Analyze Hair
    public HairAnalysis analyzeHair(HairQuestionnaireRequest request) {

        HairAnalysis analysis = new HairAnalysis();

        analysis.setHairType(request.getHairType());
        analysis.setScalpCondition(request.getScalpCondition());
        analysis.setHairFall(request.getHairFall());
        analysis.setDandruff(request.getDandruff());
        analysis.setLifestyle(request.getLifestyle());
        analysis.setDiet(request.getDiet());

        // Dummy Hair Health Score
        analysis.setHairHealthScore(80);

        // Dummy Recommendation
        analysis.setRecommendation(
                "Use Neem, Aloe Vera, Coconut Oil, Green Tea, and increase protein intake.");

        return hairAnalysisRepository.save(analysis);
    }
}