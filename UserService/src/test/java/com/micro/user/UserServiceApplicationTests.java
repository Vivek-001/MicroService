package com.micro.user;

import com.micro.user.entity.Rating;
import com.micro.user.external.service.RatingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceApplicationTests {

    @Autowired
    private RatingService ratingService;

    @Test
    void contextLoads() {
    }

    @Test
    void createRating() {
       // Rating rating = Rating.builder().ratingId("10").userId(" ").hotelId(" ").feedback("this rating has created by the using of an feign client").build();

		Rating rating= new Rating();
		rating.setRatingId("10");
		rating.setUserId(" ");
		rating.setHotelId(" ");
		rating.setFeedback("this is created by using the feign");

		Rating savedRating = ratingService.createRating(rating);
        System.out.println(" Rating created by using the feign  " + savedRating);

	}


}
