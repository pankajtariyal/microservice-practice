package com.service.Service_User.service;

import com.netflix.discovery.converters.Auto;
import com.service.Service_User.model.Hotel;
import com.service.Service_User.model.Rating;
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
import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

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
                ResponseEntity<Rating[]> arrayList = restTemplate.getForEntity("http://SERVICE-RATING/rating/user/"+ user.getId(), Rating[].class);
                assert arrayList.getBody() != null;
                List<Rating> list = Arrays.stream(arrayList.getBody()).map(rating->{
                    ResponseEntity<Hotel> hotel = restTemplate.getForEntity("http://SERVICE-HOSTEL/hotel/"+ rating.getHotelId(),Hotel.class);
                    Hotel hotel1 = hotel.getBody();
                    rating.setHotel(hotel1);
                    return rating;
                }).collect(Collectors.toList());
                user.setRatings(list);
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
                Rating[] arrayList = restTemplate.getForObject("http://SERVICE-RATING/rating/user/"+ user.getId(), Rating[].class);
                System.out.println(arrayList);
                assert arrayList != null;
                List<Rating> ratings = Arrays.asList(arrayList);
                ratings.stream().map(rating -> {
                    ResponseEntity<Hotel> hotel = restTemplate.getForEntity("http://SERVICE-HOSTEL/hotel/"+ rating.getHotelId(),Hotel.class);
                    Hotel hotel1 = hotel.getBody();
                    rating.setHotel(hotel1);
                    return rating;
                }).collect(Collectors.toList());
                user.setRatings(ratings);
                return new ResponseEntity<>(user, HttpStatus.OK);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
    }

}
