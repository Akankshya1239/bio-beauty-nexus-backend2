package com.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.entity.Recommendation;
import com.model.repository.RecommendationRepository;

@Service
public class RecommendationService {

    @Autowired
    private RecommendationRepository recommendationRepository;

    public Recommendation generateRecommendation(String skinType,
                                                 String hairType,
                                                 String acne,
                                                 String hairFall) {

        Recommendation recommendation = new Recommendation();

        // Skin Recommendation
        if ("Oily".equalsIgnoreCase(skinType)
                && "Yes".equalsIgnoreCase(acne)) {

            recommendation.setSkinRecommendation(
                    "Use Neem Face Wash, Aloe Vera Gel and Green Tea.");

        } else if ("Dry".equalsIgnoreCase(skinType)) {

            recommendation.setSkinRecommendation(
                    "Use Honey, Aloe Vera and Coconut Oil.");

        } else {

            recommendation.setSkinRecommendation(
                    "Maintain a regular skincare routine.");
        }

        // Hair Recommendation
        if ("Curly".equalsIgnoreCase(hairType)
                && "High".equalsIgnoreCase(hairFall)) {

            recommendation.setHairRecommendation(
                    "Use Rosemary Oil, Onion Juice and Protein-rich Diet.");

        } else {

            recommendation.setHairRecommendation(
                    "Use Coconut Oil and Mild Herbal Shampoo.");
        }

        recommendation.setIngredients(
                "Aloe Vera, Neem, Turmeric, Honey, Green Tea, Vitamin C");

        recommendation.setProductSuggestion(
                "Organic Herbal Skincare Kit");

        return recommendationRepository.save(recommendation);
    }
}