package com.finalprojem.GeziRehberi.repository;

import com.finalprojem.GeziRehberi.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    // Bir mekana ait yorumları bulmak için özel metod
    List<Comment> findByPlaceId(Long placeId);
}