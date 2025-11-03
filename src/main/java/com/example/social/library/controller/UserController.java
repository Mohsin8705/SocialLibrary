package com.example.social.library.controller;

import com.example.social.library.entity.User;
import com.example.social.library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User>findAll(){
        return userService.findAll();
    }
    @PostMapping
    public User addNew(@RequestBody User use){
        return userService.addNew(use);
    }
    @GetMapping("/{id}")
    public ResponseEntity Find(@PathVariable Long id){
        return userService.FindId(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id,@RequestBody User use){
        return userService.update(id,use);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity delete (@PathVariable Long id){
        return userService.delete(id);
    }
}
