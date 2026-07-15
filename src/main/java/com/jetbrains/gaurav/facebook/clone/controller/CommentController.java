package com.jetbrains.gaurav.facebook.clone.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.jetbrains.gaurav.facebook.clone.model.User;
import com.jetbrains.gaurav.facebook.clone.model.Comment;
import com.jetbrains.gaurav.facebook.clone.model.Post;
import com.jetbrains.gaurav.facebook.clone.repository.CommentRepository;
import com.jetbrains.gaurav.facebook.clone.repository.PostRepository;
import com.jetbrains.gaurav.facebook.clone.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class CommentController {
    
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CommentRepository commentRepository;

    @PostMapping("/comments")
    public Comment addNewComment(@RequestParam Long userId, @RequestParam Long postId, @RequestBody Comment newComment) {

        User commenter = userRepository.findById(userId).orElse(null);
        
        Post targetPost = postRepository.findById(postId).orElse(null);

        if(targetPost == null || commenter == null)
        {
            return null;
        }

        newComment.setAuthor(commenter);
        newComment.setPost(targetPost);
        newComment.setCreatedAt(LocalDateTime.now());


        return commentRepository.save(newComment);
    }

    @GetMapping("/comments")
    public List<Comment> showAllComments()
    {
        return commentRepository.findAll();
    }
    
}
    


