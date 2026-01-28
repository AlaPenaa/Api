package com.example.forobackend.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "posts")
public class Post {
    @Id
    @GeneratedValue
    private UUID id;

    private String image;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    private int likes;

    public Post() {
    }

    public Post(String image, String title, String content) {
        this.image = image;
        this.title = title;
        this.content = content;
        this.likes = 0;
    }

    //Getters y Setters
    public UUID getId() {return id;}
    public void setId(UUID id) {this.id = id;}
    public String getImage() {return image;}
    public void setImage(String image) {this.image = image;}
    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}
    public String getContent() {return content;}
    public void setContent(String content) {this.content = content;}
    public int getLikes() {return likes;}
    public void setLikes(int likes) {this.likes = likes;}
}
