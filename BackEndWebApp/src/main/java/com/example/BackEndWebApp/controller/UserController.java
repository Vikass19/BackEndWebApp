package com.example.BackEndWebApp.controller;

import com.example.BackEndWebApp.model.User;
import com.example.BackEndWebApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/")
public class UserController {
    @Autowired
    private UserService service;

    @PostMapping("/register")
    public String register(@RequestBody User user){
        return service.register(user);
    }

    @PostMapping("/login")
    String login(@RequestParam String username , @RequestParam String password){
        return service.login(username , password);
    }

}
