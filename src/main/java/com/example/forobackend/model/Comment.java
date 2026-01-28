package com.example.forobackend.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String author;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    public Comment(){
    }

    public Comment(String author, String content, Post post){
        this.author = author;
        this.content = content;
        this.post = post;
    }

    //Getters y Setters
    public UUID getId(){return id;}
    public void setId(UUID id){this.id = id;}
    public String getAuthor() {return author;}
    public void setAuthor(String author) {this.author = author;}
    public String getContent() {return content;}
    public void setContent(String content) {this.content = content;}
    public Post getPost() {return post;}
    public void setPost(Post post) {this.post = post;}
}
