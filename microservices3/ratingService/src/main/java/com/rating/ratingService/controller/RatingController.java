package com.rating.ratingService.controller;

import com.rating.ratingService.entity.Rating;
import com.rating.ratingService.service.RatingService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
@RequiredArgsConstructor

public class RatingController {
    private final RatingService ratingService;
    @PostMapping
    public ResponseEntity<Rating> craete(@RequestBody Rating rating){
        return ResponseEntity.status(HttpStatus.CREATED).body(ratingService.create(rating));
    }
    @GetMapping
   public ResponseEntity<List<Rating>> getRatting (){
        return ResponseEntity.ok(ratingService.getAll());
   }

   @GetMapping("/users/{userId}")
   public ResponseEntity<List<Rating>> findByUserId(@PathVariable String userId){
        return ResponseEntity.ok(ratingService.getRatingByUserId(userId));
   }

    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> findByHotelId(@PathVariable String hotelId){
        return ResponseEntity.ok(ratingService.getRatingByHotelId(hotelId));
    }

}
