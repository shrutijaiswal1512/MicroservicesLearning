package com.hotel.hotelService.controller;

import com.hotel.hotelService.entity.Hotel;
import com.hotel.hotelService.service.HotelService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor

public class HotelController {
    private final HotelService hotelService;

    //create
    @PostMapping
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel){
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.create(hotel));
    }
    // get single

    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getSingle(@PathVariable String hotelId) {
      return  ResponseEntity.status(HttpStatus.OK).body(hotelService.getsingle(hotelId));
    }
    // getallHotel
@GetMapping
public ResponseEntity<List<Hotel>> getAll() {
    return ResponseEntity.ok(hotelService.getAll());


}

}

