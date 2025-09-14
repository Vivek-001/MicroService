package com.micro.user.service;


import com.micro.user.entity.Hotel;
import com.micro.user.entity.Rating;
import com.micro.user.entity.UserEntity;

import com.micro.user.exception.UserNotFoundException;
import com.micro.user.external.service.HotelService;
import com.micro.user.repository.UserRepository;

import org.slf4j.Logger;           // ✅ Correct
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
    @Autowired
    private HotelService hotelService;
    @Override
    public UserEntity save(UserEntity userentity) {
        userentity.setUserId(UUID.randomUUID().toString());
        userRepository.save(userentity);
        return userentity;
    }

    @Override
    public UserEntity getUserByUsername(String userId) {
        UserEntity userEntity = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User with user id " + userId + " not found in db"));

        // fetch rating  of above user from rating service
        //  http://localhost:8083/get_rating_by_userId/4d1da92f-3cbc-40c9-9211-41ccd3304b26
       // Rating[] ratingOfUser = restTemplate.getForObject("http://localhost:8083/get_rating_by_userId/" + userEntity.getUserId(), Rating[].class);
        Rating[] ratingOfUser = restTemplate.getForObject("http://RATINGSERVICE/rating/get_rating_by_userId/" + userEntity.getUserId(), Rating[].class); // Removing Host and Port of Microservices and use the service_name that make an lossly couple between the microservice calling in each other

        logger.info("Ratings for user {}", (Object) ratingOfUser); //{} is a placeholder that gets replaced by the argument you pass to the logger.
        logger.info("Fetching user with ID: {}", userId); // Info log

        List<Rating> ratings = Arrays.stream(ratingOfUser).toList();
        List<Rating> ratingList = ratings.stream().map(rating -> {
            //api call to hotel service to get the hotel for an particular hotel id
            http://localhost:8082/get_hotel/6c93a86b-c636-40f3-8520-1d2797e95452
            //System.out.println(rating.getHotelId());
            logger.info("Hotel id {} ", rating.getHotelId());
           // ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://localhost:8082/get_hotel/" + rating.getHotelId(), Hotel.class);
           // ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTELSERVICE/get_hotel/" + rating.getHotelId(), Hotel.class);
            //Hotel hotel = forEntity.getBody();
           // logger.info("respose status code " + forEntity.getStatusCodeValue());

            Hotel hotel=hotelService.getHotel(rating.getHotelId());
            // set the hotel to rating
            rating.setHotel(hotel);
            //return the rating
            return rating;
        }).collect(Collectors.toList());

        userEntity.setAllRating(ratingList);

        return userEntity;
    }

    @Override
    public List<UserEntity> getAllUsers() {
        List<UserEntity> allusers = userRepository.findAll();
        if (allusers.isEmpty()) {
            throw new UserNotFoundException("no any user found");
        }
        // we can implement here for fetch rating from rating service
        return allusers;
    }
}
