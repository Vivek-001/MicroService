package com.micro.user.external.service;


import com.micro.user.entity.Hotel;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Service
@FeignClient(name = "HOTELSERVICE")
public interface HotelService {

    @GetMapping("hotel/get_hotel/{hotelId}")
    Hotel getHotel(@PathVariable("hotelId") String hotelId);
}

