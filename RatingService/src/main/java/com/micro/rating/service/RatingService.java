package com.micro.rating.service;

import com.micro.rating.entity.Rating;

import java.util.List;

public interface RatingService {
    Rating create(Rating rating);
    List<Rating>getAllRating();
    List<Rating> getRatingByUserId(String UserId);
    List<Rating>getRattingByHotelId(String HotelId);
}
