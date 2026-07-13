package com.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "skin_analysis")
public class SkinAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imagePath;

    private String skinType;

    private String acne;

    private String pigmentation;

    private String dryness;

    private String wrinkles;

    private String sensitivity;

    private Integer skinHealthScore;

    private String recommendation;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public SkinAnalysis() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getSkinType() {
        return skinType;
    }

    public void setSkinType(String skinType) {
        this.skinType = skinType;
    }

    public String getAcne() {
        return acne;
    }

    public void setAcne(String acne) {
        this.acne = acne;
    }

    public String getPigmentation() {
        return pigmentation;
    }

    public void setPigmentation(String pigmentation) {
        this.pigmentation = pigmentation;
    }

    public String getDryness() {
        return dryness;
    }

    public void setDryness(String dryness) {
        this.dryness = dryness;
    }

    public String getWrinkles() {
        return wrinkles;
    }

    public void setWrinkles(String wrinkles) {
        this.wrinkles = wrinkles;
    }

    public String getSensitivity() {
        return sensitivity;
    }

    public void setSensitivity(String sensitivity) {
        this.sensitivity = sensitivity;
    }

    public Integer getSkinHealthScore() {
        return skinHealthScore;
    }

    public void setSkinHealthScore(Integer skinHealthScore) {
        this.skinHealthScore = skinHealthScore;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}