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


@RestController
public class CommentController {
    
    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CommentRepository commentRepository;

    @GetMapping("/add-comment")
    public String addNewComment(@RequestParam String content, @RequestParam Long authorId, @RequestParam Long postId) {
        User author = userRepository.findById(authorId).orElse(null);

        if(author == null)
        {
            return "Error! User not found";
        }


        Post post = postRepository.findById(postId).orElse(null);

        if(post == null)
        {
            return "Error! Post not found";
        }


        Comment newComment = new Comment(content, LocalDateTime.now(), author, post);

        commentRepository.save(newComment);

        return ("Successfully commented in " + post.getAuthor().getName() + "'s post.");


    }

    @GetMapping("/comments")
    public List<Comment> showAllComments()
    {
        return commentRepository.findAll();
    }
    
}
    


