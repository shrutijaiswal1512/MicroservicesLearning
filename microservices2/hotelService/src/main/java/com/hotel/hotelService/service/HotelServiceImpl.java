package com.hotel.hotelService.service;

import com.hotel.hotelService.entity.Hotel;
import com.hotel.hotelService.exception.ResourceNotFoundException;
import com.hotel.hotelService.repository.HotelRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor

public class HotelServiceImpl implements HotelService {
   private final HotelRepository hotelRepository;
    @Override
    public Hotel create(Hotel hotel) {
        String hotelId= UUID.randomUUID().toString();
        hotel.setId(hotelId);
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getsingle(String id) {
        return hotelRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("hotel with given id is not found")
        );
    }
}
