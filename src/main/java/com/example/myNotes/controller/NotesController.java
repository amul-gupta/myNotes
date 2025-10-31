package com.example.myNotes.controller;

import com.example.myNotes.entity.Notes;
import com.example.myNotes.service.NotesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/notes")
public class NotesController {

    @Autowired
    private NotesService notesService;

    //create
    @PostMapping("/create/{username}")
    public Notes create(@RequestBody Notes notes, @PathVariable String username)
    {
         return notesService.create(notes,username);
    }

    //update
    @PutMapping("/update/{id}")
    public Notes update(@PathVariable String id, @RequestBody Notes notes)
    {
        return notesService.update(id,notes);
    }


    //delete
    @DeleteMapping("/delete/{id}")
    public String update(@PathVariable String id)
    {
        notesService.delete(id);
        return "record deleted successfully";
    }

    //get single
    @GetMapping("/getAll")
    public List<Notes> getAll()
    {
        return notesService.getAll();
    }

    //get all
    @GetMapping("/getById/{id}")
    public Notes getSingleById(@PathVariable String id)
    {
        return notesService.getSingleById(id);
    }
}
