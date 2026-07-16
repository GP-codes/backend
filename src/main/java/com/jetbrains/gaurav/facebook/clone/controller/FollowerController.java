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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class FollowerController {

    @Autowired
    FollowerRepository followerRepository;

    @Autowired
    UserRepository userRepository;

    @PostMapping("/followers")
    public Follower createFollowConnection(@RequestParam Long followerId, @RequestParam Long followingId) {
        User follower = userRepository.findById(followerId).orElse(null);
        User following = userRepository.findById(followingId).orElse(null);

        if (follower == null || following == null) {
            return null;
        }

        Follower newFollower = new Follower();
        newFollower.setFollower(follower);
        newFollower.setFollowing(following);

        return followerRepository.save(newFollower);
    }

    @GetMapping("/followers/{userId}")
    public List<Follower> showAllFollowers(@PathVariable Long userId) {
        return followerRepository.findByFollowingId(userId);
    }

}
