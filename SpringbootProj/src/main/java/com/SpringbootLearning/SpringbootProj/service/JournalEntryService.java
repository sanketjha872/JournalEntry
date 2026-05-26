package com.SpringbootLearning.SpringbootProj.service;

import com.SpringbootLearning.SpringbootProj.entity.JournalEntity;
import com.SpringbootLearning.SpringbootProj.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public void saveEntry(JournalEntity jr){
        journalEntryRepository.save(jr);
    }

    public List<JournalEntity> getAll(){
        return journalEntryRepository.findAll();
    }

    public JournalEntity findbyId(ObjectId id){
        return journalEntryRepository.findById(id).orElse(null);
    }

    public void deleteById(ObjectId id){
        journalEntryRepository.deleteById(id);
    }
}
