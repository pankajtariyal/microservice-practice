package com.service.Service_Rating.controller;

import com.service.Service_Rating.model.Rating;
import com.service.Service_Rating.service.RatingService;
import javafx.beans.property.ReadOnlySetProperty;
import org.apache.catalina.LifecycleState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("rating")
public class RatingController {
    @Autowired
    private RatingService service;

    @GetMapping("get")
    public ResponseEntity<List<Rating>> getAllRating(){
        return service.getAllRating();
    }

    @PostMapping("create")
    public ResponseEntity<String> submitRating(@RequestBody Rating rating){
        return service.createRating(rating);
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<Rating>> getListOfSingleHotel(@PathVariable int id){
        return service.getRatingListOfSingleHotel(id);
    }

    @GetMapping("user/{id}")
    public ResponseEntity<List<Rating>> getListByUser(@PathVariable int id){
        return service.getRatingOfUser(id);
    }
}
