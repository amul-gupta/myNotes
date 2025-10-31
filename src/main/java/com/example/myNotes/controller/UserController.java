package com.example.myNotes.controller;

import com.example.myNotes.entity.User;
import com.example.myNotes.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;


    //create
    @PostMapping("/create")
    public User create(@RequestBody User user)
    {
        return userService.create(user);
    }

    //update
    @PutMapping("/update/{username}")
    public User update(@PathVariable String username, @RequestBody User user)
    {
        return userService.update(username,user);
    }

    //delete
    @DeleteMapping("/delete/{username}")
    public String delete(@PathVariable String username)
    {
        userService.delete(username);
        return "user deleted successfully!!!";
    }



    //get single
    @GetMapping("/getByUsername/{username}")
    public User getByUsername(@PathVariable String  username)
    {
        return userService.getByUsername(username);
    }
}
