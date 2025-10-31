package com.example.myNotes.service;

import com.example.myNotes.entity.Notes;
import com.example.myNotes.entity.User;
import com.example.myNotes.repository.NotesRepository;
import com.example.myNotes.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;


@Service
public class NotesService {

    @Autowired
    private NotesRepository notesRepository;

    @Autowired
    private UserRepository userRepository;

    //create
    public Notes create(Notes notes, String username)
    {
        notes.setId(UUID.randomUUID().toString());
        notes.setDate(new Date());
        //save to notes
        notesRepository.save(notes);
        //save to user list
        User user = userRepository.findByUsername(username);
        user.getList().add(notes);
        userRepository.save(user);
        return notes;
    }

    //update
    public Notes update(String id,Notes notes)
    {
        Notes oldNotes = notesRepository.findById(id).orElseThrow();
        oldNotes.setTitle(notes.getTitle());
        oldNotes.setContent(notes.getContent());
        oldNotes.setDate(new Date());
        notesRepository.save(oldNotes);
        return oldNotes;
    }

    //delete
    public void delete(String id)
    {
        Notes oldNotes = notesRepository.findById(id).orElseThrow();
        notesRepository.delete(oldNotes);
    }


    //get All
    public List<Notes> getAll()
    {
        List<Notes> list = notesRepository.findAll();
        return list;
    }


    //get single
    public Notes getSingleById(String id)
    {
        Notes oldNotes = notesRepository.findById(id).orElseThrow();
        return oldNotes;
    }
}
