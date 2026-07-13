package com.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "hair_analysis")
public class HairAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String hairType;

    private String scalpCondition;

    private String hairFall;

    private String dandruff;

    private String lifestyle;

    private String diet;

    private Integer hairHealthScore;

    private String recommendation;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public HairAnalysis() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHairType() {
        return hairType;
    }

    public void setHairType(String hairType) {
        this.hairType = hairType;
    }

    public String getScalpCondition() {
        return scalpCondition;
    }

    public void setScalpCondition(String scalpCondition) {
        this.scalpCondition = scalpCondition;
    }

    public String getHairFall() {
        return hairFall;
    }

    public void setHairFall(String hairFall) {
        this.hairFall = hairFall;
    }

    public String getDandruff() {
        return dandruff;
    }

    public void setDandruff(String dandruff) {
        this.dandruff = dandruff;
    }

    public String getLifestyle() {
        return lifestyle;
    }

    public void setLifestyle(String lifestyle) {
        this.lifestyle = lifestyle;
    }

    public String getDiet() {
        return diet;
    }

    public void setDiet(String diet) {
        this.diet = diet;
    }

    public Integer getHairHealthScore() {
        return hairHealthScore;
    }

    public void setHairHealthScore(Integer hairHealthScore) {
        this.hairHealthScore = hairHealthScore;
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