package com.micro.user.controller;

import com.micro.user.entity.UserEntity;
import com.micro.user.service.UserService;

import com.micro.user.service.UserServiceImpl;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class userController {
 @Autowired
    private UserService userService;
    private static final Logger logger = LoggerFactory.getLogger(userController.class);


    @PostMapping("/create_user")
    ResponseEntity<?> saveUser(@RequestBody UserEntity user) {
       UserEntity userEntity = userService.save(user);
       System.out.println(userEntity.getName() + " " + userEntity.getEmail()+ " " + userEntity.getAllRating());
        return ResponseEntity.status(HttpStatus.CREATED).body(userEntity);
    }
   int retryCount=1;
    @GetMapping("/get_user/{userId}")
    //@CircuitBreaker(name="ratingHotelBreaker",fallbackMethod = "ratingHotelFallback")
    //@Retry(name = "ratingHotelService", fallbackMethod = "ratingHotelFallback")
    @RateLimiter(name = "userRateLimiter", fallbackMethod = "ratingHotelFallback")
    ResponseEntity<?> getUser(@PathVariable  String userId) {
        logger.info("retry count : {}", retryCount);
        retryCount++;
        UserEntity userEntity = userService.getUserByUsername(userId);
        return ResponseEntity.ok().body(userEntity);
    }
// creating fall back method for circuit breaker
    public ResponseEntity<?> ratingHotelFallback(@PathVariable String userId, Exception ex) {
        logger.info("FallBack is executed because service is down :{} ", ex.getMessage());

     UserEntity userEntity = new UserEntity();
     userEntity.setUserId("15");
     userEntity.setEmail("15@gmail.com");
     userEntity.setName("vivek kumar");
     userEntity.setAbout("i am developer");
     return ResponseEntity.status(HttpStatus.OK).body(userEntity);
    }
    @GetMapping("/get_all_user")
    ResponseEntity<?> getAllUser() {
        List<UserEntity> allUser = userService.getAllUsers();
        return ResponseEntity.ok().body(allUser);
    }
    @GetMapping("/test")
    ResponseEntity<?> getSimple() {
        System.out.println("enter in  test");
        return ResponseEntity.ok().body(" i am good");
    }
}
