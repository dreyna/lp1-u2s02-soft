package com.example.spring_ejemplo.controller;

import com.example.spring_ejemplo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/posts")
public class PostController {
    @Autowired
    PostService postService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("posts", postService.listar());
        return "posts";
    }

}
