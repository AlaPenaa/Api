package com.example.forobackend.repository;

import com.example.forobackend.model.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LikeRepository extends JpaRepository<PostLike, UUID> {
    boolean existsByUser_IdAndPost_Id(UUID userId, UUID postId);

    long countByPostId(UUID postId);
}
