package com.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.dto.SkinAnalysisRequest;
import com.model.entity.SkinAnalysis;
import com.model.repository.SkinAnalysisRepository;

@Service
public class SkinAnalysisService {

    @Autowired
    private SkinAnalysisRepository skinAnalysisRepository;

    @Autowired
    private AIAnalysisService aiAnalysisService;

    // Analyze and Save Skin Analysis
    public SkinAnalysis analyzeSkin(String imagePath) {

        // Get AI Result
        SkinAnalysisRequest result = aiAnalysisService.analyzeSkin(imagePath);

        SkinAnalysis analysis = new SkinAnalysis();

        analysis.setImagePath(result.getImagePath());
        analysis.setSkinType(result.getSkinType());
        analysis.setAcne(result.getAcne());
        analysis.setPigmentation(result.getPigmentation());
        analysis.setDryness(result.getDryness());
        analysis.setWrinkles(result.getWrinkles());
        analysis.setSensitivity(result.getSensitivity());

        // Dummy Health Score
        analysis.setSkinHealthScore(85);

        // Dummy Recommendation
        analysis.setRecommendation(
                "Use Aloe Vera, Neem, Vitamin C and drink 2.5L water daily.");

        return skinAnalysisRepository.save(analysis);
    }
}