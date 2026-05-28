package com.SpringbootLearning.SpringbootProj.controller;

import com.SpringbootLearning.SpringbootProj.entity.User;
import com.SpringbootLearning.SpringbootProj.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getALLusers(){
        return userService.getAll();
    }

    @PostMapping
    public ResponseEntity createUser(@RequestBody User user){
        userService.saveEntry(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping("name/{name}")
    public ResponseEntity<User> getbyName(@PathVariable String name){
           User user = userService.findByUsername(name);
           if(user != null){
               return new ResponseEntity<>(user,HttpStatus.OK);
           }
           return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{userName}")
    public ResponseEntity updateUser(@RequestBody User newUser, @PathVariable String userName){
        User userinDB = userService.findByUsername(userName);
        if(userinDB != null){
            userinDB.setUsername(newUser.getUsername());
            userinDB.setPassword(newUser.getPassword());
            userService.saveEntry(userinDB);
            return new ResponseEntity<>(userinDB,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public void deleteALL(){
        userService.deleteALL();
    }
}
