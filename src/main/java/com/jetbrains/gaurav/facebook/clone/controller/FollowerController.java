package com.jetbrains.gaurav.facebook.clone.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.jetbrains.gaurav.facebook.clone.repository.FollowerRepository;
import com.jetbrains.gaurav.facebook.clone.repository.UserRepository;
import com.jetbrains.gaurav.facebook.clone.model.Follower;
import com.jetbrains.gaurav.facebook.clone.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class FollowerController {

    @Autowired
    FollowerRepository followerRepository;

    @Autowired
    UserRepository userRepository;

    @GetMapping("/follow")
    public String addFollower(@RequestParam Long followerId, @RequestParam Long followingId) {

        User follower = userRepository.findById(followerId).orElse(null);

        User following = userRepository.findById(followingId).orElse(null);

        if((follower == null) || (following == null))
        {
            return "Sorry, user could not be found!";
        }

        Follower newFollower = new Follower(follower, following, LocalDateTime.now());

        followerRepository.save(newFollower);

        return(newFollower.getFollower().getName() + " started following " + newFollower.getFollowing().getName() + "!");
    }
    
    @GetMapping("/followers")
    public List<Follower> showAllFollowers(@RequestParam Long userId) 
    {
        return followerRepository.findByFollowingId(userId);
    }

}
