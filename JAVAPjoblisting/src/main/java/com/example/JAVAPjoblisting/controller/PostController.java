package com.example.JAVAPjoblisting.controller;

import java.io.IOException;
import java.util.List;

import com.example.JAVAPjoblisting.PostRepository;
import com.example.JAVAPjoblisting.models.Post;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class PostController {

    @Autowired
    PostRepository repo;

    @Hidden
    @RequestMapping(value = "/")
    public void redirect(HttpServletResponse res) throws IOException{
        res.sendRedirect("/swagger-ui/index.html");
    }

    @GetMapping("/posts")
    public List<Post> getAllPosts(){
        List<Post> posts = repo.findAll();
        System.out.println("Number of posts: " + posts.size());
        return posts;
    }
}
