package com.micro.rating.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
//import org.springframework.data.mongodb.core.mapping.Document;
//@Document(collection = "user_ratings")   // tells MongoDB to use this collection

@Entity
@Table(name = "rating_service")
public class Rating {
    @Id
    private String ratingId;  // maps to MongoDB _id field

    private String userId;
    private String hotelId;
    private String rating;
    private String feedback;

    // Getters and Setters
    public String getRatingId() {
        return ratingId;
    }

    public void setRatingId(String ratingId) {
        this.ratingId = ratingId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getHotelId() {
        return hotelId;
    }

    public void setHotelId(String hotelId) {
        this.hotelId = hotelId;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}
