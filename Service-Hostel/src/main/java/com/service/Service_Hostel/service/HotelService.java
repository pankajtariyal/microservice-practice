package com.service.Service_Hostel.service;

import com.service.Service_Hostel.external.service.RatingService;
import com.service.Service_Hostel.external.service.UserService;
import com.service.Service_Hostel.model.Hotel;
import com.service.Service_Hostel.model.Rating;
import com.service.Service_Hostel.model.User;
import com.service.Service_Hostel.repository.HotelRepository;
import jdk.internal.dynalink.linker.LinkerServices;
import jdk.nashorn.internal.runtime.regexp.joni.constants.RegexState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private RatingService ratingService;

    @Autowired
    private UserService userService;

    @Autowired
    private RestTemplate restTemplate;

    public ResponseEntity<List<Hotel>> getAllHotel(){
        List<Hotel> hotelList = hotelRepository.findAll();
        if(!hotelList.isEmpty()){
            for(Hotel hotel :hotelList){
                ResponseEntity<List<Rating>> listResponseEntity = ratingService.getListOfSingleHotel(hotel.getHotelId());
                assert listResponseEntity.getBody() != null;
                List<Rating> ratingList = listResponseEntity.getBody().stream().map(rating -> {
                    ResponseEntity<User> user = userService.getUserById(rating.getUserId());
                    assert user.getBody()!=null;
                    rating.setUser(user.getBody());
                    return rating;
                }).collect(Collectors.toList());
                hotel.setRatings(ratingList);
            }

            return ResponseEntity.ok(hotelList);
        }
        else{
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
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
                Hotel hotel = optionalHotel.get();
//                ArrayList arrayList = restTemplate.getForObject("http://SERVICE-RATING/rating/"+hotel.getHotelId(),ArrayList.class);
//                if(arrayList!=null){
//                    hotel.setRatings(arrayList);
//                }

                ResponseEntity<List<Rating>> listResponseEntity = ratingService.getListOfSingleHotel(hotel.getHotelId());
                assert listResponseEntity.getBody() != null ;
                List<Rating> ratingList = listResponseEntity.getBody().stream().map(rating -> {
                    ResponseEntity<User> userResponseEntity= userService.getUserById(rating.getUserId());
                    assert userResponseEntity.getBody()!=null;
                    rating.setUser(userResponseEntity.getBody());
                    return rating;
                }).collect(Collectors.toList());
                hotel.setRatings(ratingList);
                return new ResponseEntity<>(hotel,HttpStatus.OK);
            }
            else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(null,HttpStatus.CONFLICT);
    }

    public ResponseEntity<Hotel> getHotel(int id) {
        try
        {
            Optional<Hotel> hotel = hotelRepository.findById(id);
            if(hotel.isPresent()){
                return ResponseEntity.ok(hotel.get());
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new Hotel(),HttpStatus.ACCEPTED);
    }
}
