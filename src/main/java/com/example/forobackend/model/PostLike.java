package com.example.forobackend.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(
        name = "post_likes",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"user_id", "post_id"})
        }
)
public class PostLike {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    public PostLike(){}

    public PostLike(User user, Post post){
        this.user = user;
        this.post = post;
    }

    public UUID getId() {return id;}
    public User getUser() {return user;}
    public Post getPost() {return post;}
    public void setId(UUID id) {this.id = id;}
    public void setUser(User user) {this.user = user;}
    public void setPost(Post post) {this.post = post;}
}
