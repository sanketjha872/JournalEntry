package com.SpringbootLearning.SpringbootProj.service;

import com.SpringbootLearning.SpringbootProj.entity.JournalEntity;
import com.SpringbootLearning.SpringbootProj.entity.User;
import com.SpringbootLearning.SpringbootProj.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    public void saveEntry(JournalEntity jr, String username){
        User user = userService.findByUsername(username);
        jr.setDate(LocalDateTime.now());
        JournalEntity saved = journalEntryRepository.save(jr);
        user.getJournalEntities().add(saved);
        userService.saveEntry(user);
    }
    public void saveEntry(JournalEntity jr){
        journalEntryRepository.save(jr);
    }

    public List<JournalEntity> getAll(){
        return journalEntryRepository.findAll();
    }

    public JournalEntity findbyId(ObjectId id){
        return journalEntryRepository.findById(id).orElse(null);
    }

    public void deleteById(ObjectId id, String username){
        User user = userService.findByUsername(username);
        user.getJournalEntities().removeIf(x -> x.getId().equals(id));
        userService.saveEntry(user);
        journalEntryRepository.deleteById(id);
    }
}
