package com.service.Service_Hostel.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Rating {
    private int ratingId;
    private int hotelId;
    private int userId;
    private int rating;
    private String feedback;
    private User user;
}

