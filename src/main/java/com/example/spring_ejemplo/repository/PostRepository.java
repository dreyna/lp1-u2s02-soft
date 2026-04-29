package com.example.spring_ejemplo.repository;

import com.example.spring_ejemplo.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
