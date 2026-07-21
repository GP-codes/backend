package com.jetbrains.gaurav.facebook.clone.controller;

import java.util.ArrayList;
import java.util.List;
import com.jetbrains.gaurav.facebook.clone.model.User;
import com.jetbrains.gaurav.facebook.clone.repository.UserRepository;
import com.jetbrains.gaurav.facebook.clone.dto.userDTO;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/users")
    public User createNewUser(@Valid @RequestBody User newUser) {
        // TODO: process POST request

        return userRepository.save(newUser);
    }

    @GetMapping("/users")
    public List<userDTO> showAllUsers() {
        List<User> rawUsers = userRepository.findAll();

        List<userDTO> safeusers = new ArrayList<>();

        for (User user : rawUsers) {
            userDTO safebox = new userDTO();

            safebox.setId(user.getId());
            safebox.setEmail(user.getEmail());
            safebox.setName(user.getName());

            safeusers.add(safebox);
        }

        return safeusers;
    }

}
