package com.example.myNotes.repository;

import com.example.myNotes.entity.Notes;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotesRepository extends MongoRepository<Notes,String> {
}
