package com.micro.user.external.service;

import com.micro.user.entity.Rating;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@Service
@FeignClient(name = "RATINGSERVICE")
public interface RatingService {

    //get rating
//    @GetMapping("rating/get_rating_by_userId/{userId}")
//    Rating getRatingByUserId(@PathVariable("userId") String userId);

    @GetMapping("rating/get_rating_by_userId/{userId}")
    ResponseEntity<?> getRatingByUserId(@PathVariable("userId") String userId);
    // we can also  make the return type==responseEntity<> for get the more information of method /api as getHeader,
    //getStatus , getBody etc.

    // post ratting
    //@PostMapping("rating/create_rating")
    //public Rating createRating(Map<String, Object> rating);
    // we can also use the map as for taking body of an api call if we do not have define as such body class(IO Request body)

    @PostMapping("rating/create_rating")
    Rating createRating(Rating rating);

//    @PostMapping("rating/create_rating")
//    ResponseEntity<?> createRating(Rating rating); // we can use the response entity as teh reyurn type and we will
    // get the body, header, static code from the response entity.

    //delete rating
    @DeleteMapping("rating/delete_rating/{ratingId}")
    Rating deleteRating(@PathVariable("ratingId") String ratingId);


    //update rating
    @PutMapping("rating/update_rating/{ratingId}")
    Rating updateRating(@PathVariable("ratingId") String ratingId, Rating rating);
}


///in the rating controller we declared and define the api as  like this below but in the feign declarative approach
/// we do not have to define it here too, only we have to declare the api signature of API -> spring automatically provide the implementation of it.
//    @GetMapping("rating/get_all_rating")
//    ResponseEntity<?> getAllRating() {
//        return ResponseEntity.status(HttpStatus.OK).body(ratingService.getAllRating());
//    }

//    @GetMapping("rating/get_rating_by_userId/{userId}")
//    ResponseEntity<?> getRating(@PathVariable("userId") String userId) {
//        System.out.println("enter in getting rating of user id");
//        return ResponseEntity.status(HttpStatus.OK).body(ratingService.getRatingByUserId(u
//}

//    @PostMapping("rating/create_rating")
//    ResponseEntity<?> createRating(@RequestBody Rating rating) {
//        System.out.println("come for create an rating  ");
//        Rating rating1= ratingService.create(rating);
//        System.out.println(rating1.getRating()+ " " + rating1.getFeedback() + " " + rating1.getHotelId() + " "+ rating1.getUserId());
//        return ResponseEntity.status(HttpStatus.CREATED).body(rating1);
//    }

