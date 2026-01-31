package com.service.Service_User.service;

import com.service.Service_User.model.User;
import com.service.Service_User.repository.UserRepository;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.jws.soap.SOAPBinding;
import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<List<User>> getAllUser(){
        List<User> userList = userRepository.findAll();
        return userList.isEmpty()?new ResponseEntity<>(null, HttpStatus.NO_CONTENT): ResponseEntity.ok(userList);
    }

    public ResponseEntity<String> createUser(User user){
        try{
            Optional<User> optionalUser = userRepository.findById(user.getId());
            if(optionalUser.isPresent()){
                return new ResponseEntity<>("User already Exits.", HttpStatus.CONFLICT);
            }
            else {
                userRepository.save(user);
                return new ResponseEntity<>("User saved successfully.", HttpStatus.CONFLICT);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(null,HttpStatus.BAD_GATEWAY);
    }

    public ResponseEntity<User> getUserById(int id){
        try{
            Optional<User> optionalUser = userRepository.findById(id);
            if(optionalUser.isPresent()){
                return new ResponseEntity<>(optionalUser.get(), HttpStatus.CONFLICT);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
    }

}
