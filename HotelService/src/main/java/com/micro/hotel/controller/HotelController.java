package com.micro.hotel.controller;

import com.micro.hotel.entity.Hotel;
import com.micro.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotel")
public class HotelController {
    @Autowired
    HotelService hotelService;

    @PostMapping("/create_hotel")
    ResponseEntity<?> createHotel(@RequestBody Hotel hotel) {
        System.out.println(hotel.getId()+ "    " + hotel.getName() + " " +hotel.getAbout() + " " + hotel.getLocation());
        Hotel hotel1=hotelService.createHotel(hotel);
        System.out.println(hotel1.getId()+ "    " + hotel1.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(hotel1);
    }
//
//    @GetMapping("/get_hotel")  //http://localhost:8082/get_hotel?hotelId:6c93a86b-c636-40f3-8520-1d2797e95452
//    ResponseEntity<?> getAllHotels(@RequestParam String hotelId) {
//        return ResponseEntity.status(HttpStatus.OK).body(hotelService.getHotelById(hotelId));
//    }

    @GetMapping("/get_hotel/{hotelId}")
    public ResponseEntity<Hotel> getHotel(@PathVariable String hotelId) {
        return ResponseEntity.ok(hotelService.getHotelById(hotelId));
    }


    @GetMapping("/get_all_hotel")
    ResponseEntity<?> getAllHotels() {
        return ResponseEntity.status(HttpStatus.OK).body(hotelService.getAllHotels());
    }
}
