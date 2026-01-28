package com.example.forobackend.dto;

import java.util.UUID;

public class CommentRequest {
    private UUID postId;
    private String author;
    private String content;

    public CommentRequest(){}

    public CommentRequest(UUID postId, String author, String content) {
        this.postId = postId;
        this.author = author;
        this.content = content;
    }

    public UUID getPostId() {return postId;}
    public String getAuthor() {return author;}
    public String getContent() {return content;}
    public void setPostId(UUID postId) {this.postId = postId;}
    public void setAuthor(String author) {this.author = author;}
    public void setContent(String content) {this.content = content;}
}
