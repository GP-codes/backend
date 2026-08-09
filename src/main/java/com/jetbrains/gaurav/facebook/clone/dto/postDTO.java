package com.jetbrains.gaurav.facebook.clone.dto;

import java.time.LocalDateTime;

public class postDTO {
    private Long id;
    private String content;
    private LocalDateTime createdAt;
    private userDTO author;

    public postDTO(){

    }

    public postDTO(Long id, String content, LocalDateTime createdAt, userDTO author){
        this.id = id;
        this.content = content;
        this.createdAt = createdAt;
        this.author = author;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public userDTO getAuthor() {
        return author;
    }

    public void setAuthor(userDTO author) {
        this.author = author;
    }

    
}
