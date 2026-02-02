package com.service.Service_Hostel.controller;

import com.service.Service_Hostel.model.Hotel;
import com.service.Service_Hostel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("hotel")
public class HotelController {
    @Autowired
    private HotelService service;

    @GetMapping("get")
    public ResponseEntity<List<Hotel>> getAllHotel(){
        return service.getAllHotel();
    }

    @PostMapping("create")
    public ResponseEntity<String> createHotel(@RequestBody Hotel hotel){
        return  service.createHotel(hotel);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable int id){
        return  service.getHotelById(id);
    }

    @GetMapping("hotel/{id}")
    public ResponseEntity<Hotel> getHotel(@PathVariable int id){
        return  service.getHotel(id);
    }
}
