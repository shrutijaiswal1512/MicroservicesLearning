package com.hotel.hotelService.service;

import com.hotel.hotelService.entity.Hotel;

import java.util.List;

public interface HotelService {

    // craete
    Hotel create(Hotel hotel);

    //getall
    List<Hotel> getAll();

    //getsingle
    Hotel getsingle(String id);

}
