package com.example.forobackend.controller;


import com.example.forobackend.model.Post;
import com.example.forobackend.model.PostLike;
import com.example.forobackend.model.User;
import com.example.forobackend.repository.LikeRepository;
import com.example.forobackend.repository.PostRepository;
import com.example.forobackend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/posts")
@CrossOrigin
public class PostController {
    private final PostRepository postRepository;
    private final LikeRepository likeRepository;
    private final UserRepository userRepository;

    public PostController(
            LikeRepository likeRepository,
            PostRepository postRepository,
            UserRepository userRepository
    ){
        this.likeRepository = likeRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    //Obtener todas las publicaciones
    @GetMapping
    public List<Post> getAllPost(){
        return postRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable String id) {
        Optional<Post> post = postRepository.findById(UUID.fromString(id));
        if (post.isPresent()) {
            return ResponseEntity.ok(post.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //Crear publición (Moderador)
    @PostMapping
    public Post createPost(@RequestBody Post post){
        post.setLikes(0);
        return postRepository.save(post);
    }

    //Añadir like
    /*@PostMapping("/{id}/like")
    public void likePost(@PathVariable UUID id){
        Post post = postRepository.findById(id).orElseThrow();
        post.setLikes(post.getLikes()+1);
        postRepository.save(post);
    }*/

    @PostMapping("/{postId}/like")
    public ResponseEntity<?> likePost(
            @PathVariable UUID postId,
            @RequestParam UUID userId
    ) {
        if (likeRepository.existsByUser_IdAndPost_Id(userId, postId)) {
            return ResponseEntity.badRequest().body("Ya diste like");
        }

        Post post = postRepository.findById(postId).orElseThrow();
        User user = userRepository.findById(userId).orElseThrow();

        likeRepository.save(new PostLike(user, post));

        long likesCount = likeRepository.countByPostId(postId);
        return ResponseEntity.ok(likesCount);
    }
}
