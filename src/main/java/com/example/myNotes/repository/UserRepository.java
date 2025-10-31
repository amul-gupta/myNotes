package com.example.myNotes.repository;

import com.example.myNotes.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String > {

    User findByUsername(String username);
}
