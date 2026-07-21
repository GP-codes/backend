package com.jetbrains.gaurav.facebook.clone.controller;

import java.time.LocalDateTime;

import java.util.List;

import com.jetbrains.gaurav.facebook.clone.model.User;
import com.jetbrains.gaurav.facebook.clone.model.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.jetbrains.gaurav.facebook.clone.repository.PostRepository;
import com.jetbrains.gaurav.facebook.clone.repository.UserRepository;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class PostController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/posts")
    public Post createNewPost(@RequestParam Long userId, @Valid @RequestBody Post newPost) {
        User author = userRepository.findById(userId).orElse(null);

        if (author == null) {
            return null;
        }

        newPost.setAuthor(author);
        newPost.setCreatedAt(LocalDateTime.now());

        return postRepository.save(newPost);

    }

    @GetMapping("/posts")
    public List<Post> showAllPosts() {
        return postRepository.findAll();
    }

    @DeleteMapping("/posts/{postId}")
    public String deletePost(@PathVariable Long postId) {
        if (!postRepository.existsById(postId)) {
            return "Error: Post does not exist.";
        }

        postRepository.deleteById(postId);

        return "Post " + postId + " was successfully deleted.";
    }

    @PutMapping("posts/{postId}")
    public Post updatePost(@PathVariable Long postId, @RequestBody Post updatedPostInfo) {
        Post existingpost = postRepository.findById(postId).orElse(null);

        if (existingpost == null) {
            return null;
        }

        existingpost.setContent(updatedPostInfo.getContent());

        return postRepository.save(existingpost);

    }

}
