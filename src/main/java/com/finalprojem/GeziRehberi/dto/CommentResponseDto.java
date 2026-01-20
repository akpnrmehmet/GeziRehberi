package com.finalprojem.GeziRehberi.dto;

import java.util.Date;

public class CommentResponseDto {
    private Long id;
    private String content;
    private int score;
    private String username; // Sadece ismini döndüreceğiz, tüm user objesini değil.
    private Date createdDate;

    public CommentResponseDto() {
    }

    public CommentResponseDto(Long id, String content, int score, String username, Date createdDate) {
        this.id = id;
        this.content = content;
        this.score = score;
        this.username = username;
        this.createdDate = createdDate;
    }

    // Getter & Setter (Manuel)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
}