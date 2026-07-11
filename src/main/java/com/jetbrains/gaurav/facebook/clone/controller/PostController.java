package com.jetbrains.gaurav.facebook.clone.controller;

import java.time.LocalDateTime;

import java.util.List;

import com.jetbrains.gaurav.facebook.clone.model.User;
import com.jetbrains.gaurav.facebook.clone.model.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.jetbrains.gaurav.facebook.clone.repository.PostRepository;
import com.jetbrains.gaurav.facebook.clone.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class PostController {
    
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/add-post")
    public String addNewPost(@RequestParam String content, @RequestParam Long authorId) {
        User author = userRepository.findById(authorId).orElse(null);

        if(author == null)
        {
            return "Error: user not found!";
        }

        Post newPost = new Post(author, content, LocalDateTime.now());

        postRepository.save(newPost);

        return("Successfully posted to " + author.getName() + "'s timeline!");

    }

    @GetMapping("/posts")
    public List<Post> showAllPosts() {
        return postRepository.findAll();
    }
    
    

}
