package com.rating.ratingService.service;

import com.rating.ratingService.entity.Rating;
import com.rating.ratingService.repository.RatingRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class RatingServiceImpl implements  RatingService{
   private final RatingRepository ratingRepository;
    @Override
    public Rating create(Rating rating) {
        return  ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getAll() {
        return ratingRepository.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {
        return ratingRepository.findByHotelId(hotelId);
    }
}
