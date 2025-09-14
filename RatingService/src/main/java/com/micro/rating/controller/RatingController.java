package com.micro.rating.controller;

import com.micro.rating.entity.Rating;
import com.micro.rating.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/rating")
public class RatingController {
 @Autowired

 private  RatingService ratingService;

    @PostMapping("/create_rating")
    ResponseEntity<?> createRating(@RequestBody Rating rating) {
        System.out.println("come for create an rating  ");
        Rating rating1= ratingService.create(rating);
        System.out.println(rating1.getRating()+ " " + rating1.getFeedback() + " " + rating1.getHotelId() + " "+ rating1.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED).body(rating1);
    }

    @GetMapping("/get_all_rating")
    ResponseEntity<?> getAllRating() {
        return ResponseEntity.status(HttpStatus.OK).body(ratingService.getAllRating());
    }
    @GetMapping("/get_rating_by_userId/{userId}")
    ResponseEntity<?> getRatingByUserId(@PathVariable("userId") String userId) {
        System.out.println("enter in getting rating of user id");
        return ResponseEntity.status(HttpStatus.OK).body(ratingService.getRatingByUserId(userId));
    }

    @GetMapping("/get_rating_by_hotelId/{hotelId}")
    ResponseEntity<?> getRattingByHotelId(@PathVariable("hotelId") String hotelId) {
        return ResponseEntity.status(HttpStatus.OK).body(ratingService.getRattingByHotelId(hotelId));
    }

}
