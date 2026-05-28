package com.SpringbootLearning.SpringbootProj.service;

import com.SpringbootLearning.SpringbootProj.entity.JournalEntity;
import com.SpringbootLearning.SpringbootProj.entity.User;
import com.SpringbootLearning.SpringbootProj.repository.JournalEntryRepository;
import com.SpringbootLearning.SpringbootProj.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void saveEntry(User user){
        userRepository.save(user);
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public User findbyId(ObjectId id){
        return userRepository.findById(id).orElse(null);
    }

    public void deleteById(ObjectId id){
        userRepository.deleteById(id);
    }

    public void deleteALL(){
        userRepository.deleteAll();
    }

    public User findByUsername(String name){
        return userRepository.findByusername(name);
    }
}
