package com.micro.hotel.service;

import com.micro.hotel.entity.Hotel;

import java.util.List;

public interface HotelService {
     Hotel createHotel(Hotel hotel);
     List<Hotel> getAllHotels();
     Hotel getHotelById(String id);
}
