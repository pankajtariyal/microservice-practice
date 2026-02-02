package com.service.Service_User.controller;

import com.service.Service_User.model.User;
import com.service.Service_User.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.xml.ws.Response;
import java.util.List;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping("get/all")
    public ResponseEntity<List<User>> getAllUSer(){
        return service.getAllUser();
    }

    @PostMapping("create")
    public ResponseEntity<String> createUser(@RequestBody User user){
        return service.createUser(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserByIs(@PathVariable int id){
        return service.getUserById(id);
    }

    @GetMapping("user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id){
        return service.getUser(id);
    }

}
