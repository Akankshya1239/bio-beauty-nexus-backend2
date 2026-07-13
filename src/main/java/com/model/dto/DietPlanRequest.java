package com.model.dto;

public class DietPlanRequest {

    private String skinType;
    private String hairType;
    private Integer age;
    private String lifestyle;
    private String foodPreference;
    private String healthGoal;

    public DietPlanRequest() {
    }

    public DietPlanRequest(String skinType, String hairType, Integer age,
                           String lifestyle, String foodPreference, String healthGoal) {
        this.skinType = skinType;
        this.hairType = hairType;
        this.age = age;
        this.lifestyle = lifestyle;
        this.foodPreference = foodPreference;
        this.healthGoal = healthGoal;
    }

    public String getSkinType() {
        return skinType;
    }

    public void setSkinType(String skinType) {
        this.skinType = skinType;
    }

    public String getHairType() {
        return hairType;
    }

    public void setHairType(String hairType) {
        this.hairType = hairType;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getLifestyle() {
        return lifestyle;
    }

    public void setLifestyle(String lifestyle) {
        this.lifestyle = lifestyle;
    }

    public String getFoodPreference() {
        return foodPreference;
    }

    public void setFoodPreference(String foodPreference) {
        this.foodPreference = foodPreference;
    }

    public String getHealthGoal() {
        return healthGoal;
    }

    public void setHealthGoal(String healthGoal) {
        this.healthGoal = healthGoal;
    }
}