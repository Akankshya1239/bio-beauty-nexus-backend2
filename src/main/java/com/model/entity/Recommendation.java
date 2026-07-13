package com.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "recommendations")
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String skinRecommendation;

    private String hairRecommendation;

    private String ingredients;

    private String productSuggestion;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Recommendation() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSkinRecommendation() {
        return skinRecommendation;
    }

    public void setSkinRecommendation(String skinRecommendation) {
        this.skinRecommendation = skinRecommendation;
    }

    public String getHairRecommendation() {
        return hairRecommendation;
    }

    public void setHairRecommendation(String hairRecommendation) {
        this.hairRecommendation = hairRecommendation;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public String getProductSuggestion() {
        return productSuggestion;
    }

    public void setProductSuggestion(String productSuggestion) {
        this.productSuggestion = productSuggestion;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}