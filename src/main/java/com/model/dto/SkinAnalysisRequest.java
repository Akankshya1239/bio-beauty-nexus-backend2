package com.model.dto;

public class SkinAnalysisRequest {

    private String imagePath;
    private String skinType;
    private String acne;
    private String pigmentation;
    private String dryness;
    private String wrinkles;
    private String sensitivity;

    public SkinAnalysisRequest() {
    }

    public SkinAnalysisRequest(String imagePath, String skinType, String acne,
                               String pigmentation, String dryness,
                               String wrinkles, String sensitivity) {
        this.imagePath = imagePath;
        this.skinType = skinType;
        this.acne = acne;
        this.pigmentation = pigmentation;
        this.dryness = dryness;
        this.wrinkles = wrinkles;
        this.sensitivity = sensitivity;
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
}