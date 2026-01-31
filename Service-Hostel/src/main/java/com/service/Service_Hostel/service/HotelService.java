package com.service.Service_Hostel.service;

import com.service.Service_Hostel.model.Hotel;
import com.service.Service_Hostel.repository.HotelRepository;
import jdk.internal.dynalink.linker.LinkerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    public ResponseEntity<List<Hotel>> getAllHotel(){
        List<Hotel> hotelList = hotelRepository.findAll();
        return hotelList.isEmpty()? new ResponseEntity<>(null, HttpStatus.NOT_FOUND):ResponseEntity.ok(hotelList);
    }

    public ResponseEntity<String> createHotel(Hotel hotel){
        try{
            Optional<Hotel> optionalHotel = hotelRepository.findById(hotel.getHotelId());
            if(optionalHotel.isPresent() && hotel.getHotelId() != 0){
                return new ResponseEntity<>("Hotel already Exits.",HttpStatus.EXPECTATION_FAILED);
            }
            else{
                hotelRepository.save(hotel);
                return new ResponseEntity<>("Hotel register successfully.",HttpStatus.CREATED);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("error occur",HttpStatus.CONFLICT);
    }

    public ResponseEntity<Hotel> getHotelById(int id){
        try{
            Optional<Hotel> optionalHotel = hotelRepository.findById(id);
            if(optionalHotel.isPresent()){
                return new ResponseEntity<>(optionalHotel.get(),HttpStatus.OK);
            }
            else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(null,HttpStatus.CONFLICT);
    }
}
