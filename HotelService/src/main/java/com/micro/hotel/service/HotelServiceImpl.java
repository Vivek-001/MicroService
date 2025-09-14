package com.micro.hotel.service;

import com.micro.hotel.entity.Hotel;
import com.micro.hotel.exception.ResourceNotFoundException;
import com.micro.hotel.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
   private HotelRepository hotelRepository;

    @Override
    public Hotel createHotel(Hotel hotel) {
        hotel.setId(UUID.randomUUID().toString());

         hotelRepository.save(hotel);
        return hotel;
    }

    @Override
    public List<Hotel> getAllHotels() {

        List<Hotel>allHotel= hotelRepository.findAll();
        if(allHotel.isEmpty())
        {
            throw new ResourceNotFoundException("No Hotel found");
        }
        return allHotel;
    }

    @Override
    public Hotel getHotelById(String id) {
        return hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("no any is present for id "+ id));
    }

}
