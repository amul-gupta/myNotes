package com.example.myNotes.service;

import com.example.myNotes.entity.User;
import com.example.myNotes.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    //create
    public User create(User user)
    {
        user.setId(UUID.randomUUID().toString());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    //update
    public User update(String username, User user)
    {
        User olduser = userRepository.findByUsername(username);
        olduser.setUsername(user.getUsername());
        olduser.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(olduser);
    }

    //delete
    public void delete(String username)
    {
        User olduser = userRepository.findByUsername(username);
        userRepository.delete(olduser);
    }

    //get all
    public List<User> getAll()
    {
        return userRepository.findAll();
    }

    //get single
    public User getByUsername(String username)
    {
        User olduser = userRepository.findByUsername(username);
        return olduser;
    }
}
