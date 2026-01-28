package com.example.forobackend.controller;

import com.example.forobackend.dto.CommentRequest;
import com.example.forobackend.model.Comment;
import com.example.forobackend.model.Post;
import com.example.forobackend.repository.CommentRepository;
import com.example.forobackend.repository.PostRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/comments")
@CrossOrigin
public class CommentController {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentController(CommentRepository commentRepository, PostRepository postRepository){
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    //Crear comentario
    @PostMapping
    public Comment createComment(@RequestBody CommentRequest request){
        Post post = postRepository.findById(request.getPostId()).orElseThrow();
        Comment comment = new Comment();
        comment.setAuthor(request.getAuthor());
        comment.setContent(request.getContent());
        comment.setPost(post);
        return commentRepository.save(comment);
    }

    //Obtener comentarios del post
    @GetMapping("/posts/{postId}")
    public List<Comment> getCommentsByPost(@PathVariable UUID postId){
        Post post = postRepository.findById(postId).orElseThrow();
        return commentRepository.findByPost(post);
    }
}
