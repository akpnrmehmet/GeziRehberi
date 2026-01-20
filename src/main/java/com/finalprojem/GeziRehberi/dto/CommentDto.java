package com.finalprojem.GeziRehberi.dto;

public class CommentDto {
    private String content;
    private Long placeId;

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Long getPlaceId() { return placeId; }
    public void setPlaceId(Long placeId) { this.placeId = placeId; }
}