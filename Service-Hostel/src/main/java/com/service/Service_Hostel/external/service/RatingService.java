package com.service.Service_Hostel.external.service;

import com.service.Service_Hostel.model.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient("SERVICE-RATING")
public interface RatingService {

    @GetMapping("rating/{id}")
    public ResponseEntity<List<Rating>> getListOfSingleHotel(@PathVariable int id);

}
