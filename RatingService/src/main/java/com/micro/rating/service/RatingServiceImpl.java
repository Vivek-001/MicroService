package com.micro.rating.service;

import com.micro.rating.entity.Rating;
import com.micro.rating.exception.ResourceNotFoundException;
import com.micro.rating.repository.RatingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RatingServiceImpl implements RatingService {

    private final RatingRepository ratingRepository;
    RatingServiceImpl(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    @Override
    public Rating create(Rating rating) {
        rating.setRatingId(UUID.randomUUID().toString());
        ratingRepository.save(rating);
        return rating;
    }

    @Override
    public List<Rating> getAllRating() {
        List<Rating>list1=ratingRepository.findAll();
        if(list1.isEmpty())
            throw new ResourceNotFoundException("no any rating present");
        return list1;
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        List<Rating>list1=ratingRepository.findRatingByUserId(userId);
      if(list1.isEmpty())
       throw new ResourceNotFoundException("no any rating present");
      return list1;
    }

    @Override
    public List<Rating> getRattingByHotelId(String hotelId) {
        List<Rating>list1=ratingRepository.findRatingByHotelId(hotelId);
        if(list1.isEmpty()){
            System.out.println("no any rating present_-----------------------");
            throw new ResourceNotFoundException("no any rating present");
        }

        return list1;
    }
}
