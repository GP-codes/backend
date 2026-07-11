package com.jetbrains.gaurav.facebook.clone.controller;

import java.util.List;
import com.jetbrains.gaurav.facebook.clone.model.User;
import com.jetbrains.gaurav.facebook.clone.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class UserController {
    
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/add-user")
    public String addNewUser(@RequestParam String name, @RequestParam String email, @RequestParam String password) {
        User newUser = new User(name, email, password);

        userRepository.save(newUser);

        return "Successfully saved " + name + " to the database!";
    }

    @GetMapping("/users")
    public List<User> showAllUsers() {
        return userRepository.findAll();
    }
    
    
}
