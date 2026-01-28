package com.example.forobackend.repository;

import com.example.forobackend.model.Comment;
import com.example.forobackend.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CommentRepository extends JpaRepository<Comment, UUID>{
    List<Comment> findByPost(Post post);
}
