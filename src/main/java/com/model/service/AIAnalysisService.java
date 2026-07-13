package com.model.service;

import org.springframework.stereotype.Service;

import com.model.dto.SkinAnalysisRequest;

@Service
public class AIAnalysisService {

    public SkinAnalysisRequest analyzeSkin(String imagePath) {

        // Dummy AI Result (Later replace with Python AI model)

        SkinAnalysisRequest result = new SkinAnalysisRequest();

        result.setImagePath(imagePath);
        result.setSkinType("Combination");
        result.setAcne("Mild");
        result.setPigmentation("Low");
        result.setDryness("No");
        result.setWrinkles("No");
        result.setSensitivity("Low");

        return result;
    }
}