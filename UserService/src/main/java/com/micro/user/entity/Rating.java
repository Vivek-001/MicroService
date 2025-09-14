package com.micro.user.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//@NoArgsConstructor
//@AllArgsConstructor
//@Data
//@Builder
 public class Rating {
        private String ratingId;
        private String userId ;
        private String hotelId;
        private String rating;
        private String feedback;
       private Hotel hotel;

         public String getRatingId() {
                 return ratingId;
         }

         public void setRatingId(String ratingId) {
                 this.ratingId = ratingId;
         }

         public Hotel getHotel() {
                 return hotel;
         }

         public void setHotel(Hotel hotel) {
                 this.hotel = hotel;
         }

         public String getRating() {
                 return rating;
         }

         public void setRating(String rating) {
                 this.rating = rating;
         }

         public String getHotelId() {
                 return hotelId;
         }

         public void setHotelId(String hotelId) {
                 this.hotelId = hotelId;
         }

         public String getUserId() {
                 return userId;
         }

         public void setUserId(String userId) {
                 this.userId = userId;
         }

         public String getFeedback() {
                 return feedback;
         }

         public void setFeedback(String feedback) {
                 this.feedback = feedback;
         }
 }
