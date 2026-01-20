package com.finalprojem.GeziRehberi.dto;

public class PlaceGeminiRequest {
    private Long placeId; // Mekan ID'si
    private String question; // Kullanıcının sorusu

    // Getter ve Setter'lar
    public Long getPlaceId() { return placeId; }
    public void setPlaceId(Long placeId) { this.placeId = placeId; }
    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
}