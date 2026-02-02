package com.service.Service_Rating.service;

import com.service.Service_Rating.model.Rating;
import com.service.Service_Rating.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RatingService {

    @Autowired
    private RatingRepository repository;

    public ResponseEntity<List<Rating>> getAllRating(){
        List<Rating> ratingList  = repository.findAll();
        return ratingList.isEmpty()?new ResponseEntity<>(null, HttpStatus.NOT_FOUND):ResponseEntity.ok(ratingList);
    }

    public ResponseEntity<String> createRating(Rating rating){
        try{
            Optional<Rating> optionalRating = repository.findByUserIdAndHotelId(rating.getUserId(),rating.getHotelId());
            if(optionalRating.isPresent()){
                return new ResponseEntity<>("Rating already given by user.",HttpStatus.CONFLICT);
            }
            else {
                repository.save(rating);
                return new ResponseEntity<>("Rating successfully submitted.",HttpStatus.CREATED);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("error occur", HttpStatus.CONFLICT);
    }

    public ResponseEntity<List<Rating>> getRatingListOfSingleHotel(int hotelId){
        try{
            List<Rating> ratingList = repository.findAllByHotelId(hotelId);
            return ratingList.isEmpty()?new ResponseEntity<>(new ArrayList<>(),HttpStatus.OK):ResponseEntity.ok(ratingList);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);
    }

    public ResponseEntity<List<Rating>> getRatingOfUser(int id){
        try{
            List<Rating> ratingList  =repository.findByUserId(id);
            return ResponseEntity.ok(ratingList);

        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.Ok);
    }
}
