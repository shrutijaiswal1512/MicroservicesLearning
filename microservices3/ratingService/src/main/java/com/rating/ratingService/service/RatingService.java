package com.rating.ratingService.service;

import com.rating.ratingService.entity.Rating;

import java.util.List;

public interface RatingService {
    // create
    Rating create(Rating rating);

    // getall rating
    List<Rating> getAll();

    //get all by userid
List<Rating> getRatingByUserId(String userId);

    //get all by hote;
    List<Rating> getRatingByHotelId(String hotelId);
}
