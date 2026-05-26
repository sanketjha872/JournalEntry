package com.SpringbootLearning.SpringbootProj.controller;

import com.SpringbootLearning.SpringbootProj.entity.JournalEntity;
import com.SpringbootLearning.SpringbootProj.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {


    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntity> getAll(){
        return journalEntryService.getAll();
    }

    @PostMapping
    public boolean createEntry(@RequestBody JournalEntity jr){
        jr.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(jr);
        return true;
    }

    @GetMapping("id/{myId}")
    public JournalEntity getJrbyId(@PathVariable ObjectId myId){
        return journalEntryService.findbyId(myId);
    }

    @DeleteMapping("id/{id}")
    public void deleteByid(@PathVariable ObjectId id){
        journalEntryService.deleteById(id);
    }

    @PutMapping("id/{id}")
    public JournalEntity updatebyid(@PathVariable ObjectId id, @RequestBody JournalEntity newEntry){
        JournalEntity old = journalEntryService.findbyId(id);
        if(old != null){
            old.setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
        }
        journalEntryService.saveEntry(old);
        return old;
    }
}
