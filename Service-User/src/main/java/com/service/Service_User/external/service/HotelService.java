package com.service.Service_User.external.service;

import com.service.Service_User.model.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "SERVICE-HOSTEL")
public interface HotelService {

    @GetMapping("hotel/hotel/{id}")
    public ResponseEntity<Hotel> getHotel(@PathVariable int id);

}
