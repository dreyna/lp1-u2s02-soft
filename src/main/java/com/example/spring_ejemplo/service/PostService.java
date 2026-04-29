package com.example.spring_ejemplo.service;

import com.example.spring_ejemplo.model.Post;
import com.example.spring_ejemplo.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    @Autowired
    private PostRepository repository;
    public List<Post> listar() {
        return repository.findAll();
    }
}
