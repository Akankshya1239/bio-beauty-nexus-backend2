package com.model.dto;

public class HairQuestionnaireRequest {

    private String hairType;
    private String scalpCondition;
    private String hairFall;
    private String dandruff;
    private String lifestyle;
    private String diet;

    public HairQuestionnaireRequest() {
    }

    public HairQuestionnaireRequest(String hairType, String scalpCondition,
                                    String hairFall, String dandruff,
                                    String lifestyle, String diet) {
        this.hairType = hairType;
        this.scalpCondition = scalpCondition;
        this.hairFall = hairFall;
        this.dandruff = dandruff;
        this.lifestyle = lifestyle;
        this.diet = diet;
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
}