package com.example.myNotes.controller;

import com.example.myNotes.entity.User;
import com.example.myNotes.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    //get all
    @GetMapping("/getAll")
    public List<User> getAll()
    {
        return userService.getAll();
    }
}
