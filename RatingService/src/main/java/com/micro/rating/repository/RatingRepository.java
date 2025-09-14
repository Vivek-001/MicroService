package com.micro.rating.repository;

import com.micro.rating.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

//public interface RatingRepository extends MongoRepository<Rating, String> {
public interface RatingRepository extends JpaRepository<Rating, String> {
    List<Rating> findRatingByUserId(String userId);
    List<Rating> findRatingByHotelId(String  hotelId);
}
