package com.service.Service_User.service;

import com.netflix.discovery.converters.Auto;
import com.service.Service_User.model.User;
import com.service.Service_User.repository.UserRepository;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.jws.soap.SOAPBinding;
import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
// comment
    @Autowired
    private RestTemplate restTemplate;

    public ResponseEntity<List<User>> getAllUser(){
        List<User> userList = userRepository.findAll();
        if(!userList.isEmpty()){
            for (User user: userList){
                ArrayList arrayList = restTemplate.getForObject("http://localhost:9003/rating/user/"+ user.getId(), ArrayList.class);
                System.out.println(arrayList);
                user.setRatings(arrayList);
            }
            return ResponseEntity.ok(userList);
        }
        else {
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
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
                User user = optionalUser.get();
                ArrayList arrayList = restTemplate.getForObject("http://localhost:9003/rating/user/"+ user.getId(), ArrayList.class);
                System.out.println(arrayList);
                user.setRatings(arrayList);
                return new ResponseEntity<>(user, HttpStatus.OK);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
    }

}
