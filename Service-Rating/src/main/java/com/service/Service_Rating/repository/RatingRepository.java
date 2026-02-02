package com.service.Service_Rating.repository;

import com.service.Service_Rating.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Integer> {
    Optional<Rating> findByUserIdAndHotelId(int userId, int hotelId);
    List<Rating> findAllByHotelId(int id);

    List<Rating> findByUserId(int id);
}
