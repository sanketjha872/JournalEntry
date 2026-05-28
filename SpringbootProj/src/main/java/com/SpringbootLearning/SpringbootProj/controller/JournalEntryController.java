package com.SpringbootLearning.SpringbootProj.controller;

import com.SpringbootLearning.SpringbootProj.entity.JournalEntity;
import com.SpringbootLearning.SpringbootProj.entity.User;
import com.SpringbootLearning.SpringbootProj.service.JournalEntryService;
import com.SpringbootLearning.SpringbootProj.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {


    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping("/{username}")
    public ResponseEntity<?> getEntiresofUser(@PathVariable String username){
        User user = userService.findByUsername(username);
        List<JournalEntity> all = user.getJournalEntities();
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/{username}")
    public ResponseEntity createEntry(@RequestBody JournalEntity jr, @PathVariable String username){
        try {
        journalEntryService.saveEntry(jr,username);
        return new ResponseEntity<>(HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntity> getJrbyId(@PathVariable ObjectId myId){
        JournalEntity jr = journalEntryService.findbyId(myId);
        if(jr == null){
            return new ResponseEntity<>(jr, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("id/{username}/{id}")
    public void deleteByid(@PathVariable ObjectId id, @PathVariable String username){
        journalEntryService.deleteById(id,username);
    }

    @PutMapping("id/{username}/{id}")
    public ResponseEntity<?> updatebyid(@PathVariable ObjectId id, @RequestBody JournalEntity newEntry,
                                    @PathVariable String username){
        JournalEntity old = journalEntryService.findbyId(id);
        if(old != null){
            old.setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
            journalEntryService.saveEntry(old);
            return new ResponseEntity<>(old,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
