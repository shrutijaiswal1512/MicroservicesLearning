package com.user.service.userService.service;

import com.user.service.userService.entity.Hotel;
import com.user.service.userService.entity.Rating;
import com.user.service.userService.entity.User;
import com.user.service.userService.excepton.ResourceNotFoundException;
import com.user.service.userService.external.services.HotelService;
import com.user.service.userService.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;;

@Service

@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

private final UserRepository userRepository;
private final RestTemplate restTemplate;
// for using hotelservice as method
    private final HotelService hotelService;
private Logger logger= LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User SaveUser(User user) {
       String randomUserId= UUID.randomUUID().toString();
       user.setUserId(randomUserId);
        return userRepository.save(user);
    }



    @Override
    public List<User> getAllUser() {

        List<User> users = userRepository.findAll();

        // to get all user with rating and hotel

//        for (User user : users) {
//
//            // 1 Fetch ratings for each user
//            Rating[] ratingArray = restTemplate.getForObject(
//                    //"http://localhost:8083/ratings/users/" // removing hard coded url with service name on eureka
//                    "http://RATINGSERVICE/ratings/users/"
//                            + user.getUserId(),
//                    Rating[].class
//            );
//
//            List<Rating> ratingList = ratingArray == null
//                    ? new ArrayList<>()
//                    : Arrays.asList(ratingArray);
//
//            // 2.Fetch hotel for each rating
//            List<Rating> updatedRatings = ratingList.stream()
//                    .map(rating -> {
//
//                        Hotel hotel = restTemplate.getForObject(
//                                //"http://localhost:8082/hotels/" + rating.getHotelId(),
//                                "http://HOTELSERVICE/hotels/" + rating.getHotelId(),
//                                Hotel.class
//                        );
//
//                        rating.setHotel(hotel);
//
//                        return rating;
//
//                    })
//                    .collect(Collectors.toList());
//
//            // 4 Attach updated ratings to user
//            user.setRatings(updatedRatings);
//        }

        return users;
    }


    @Override
    public User getUser(String userId) {

        // 1. Fetch user from database
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found: " + userId
                        )
                );

        // 2. Fetch ratings from RatingService here we use resttemplete with loadbalancer localhosst is not the service on eureka hence we write rating service in url
//        Rating[] ratingOfUser = restTemplate.getForObject(
//                "http://localhost:8083/ratings/users/"
//                        + user.getUserId(),
//                Rating[].class
//        );

        Rating[] ratingOfUser = restTemplate.getForObject(
                "http://RATINGSERVICE/ratings/users/" + user.getUserId(),
                Rating[].class
        );

        // 3. Convert array into List
        List<Rating> ratingList = ratingOfUser == null
                ? new ArrayList<>()
                : Arrays.asList(ratingOfUser);

        // 4. Fetch hotel information for every rating
        List<Rating> updatedRatingList = ratingList.stream()
                .map(rating -> {

//                    Hotel hotel = restTemplate.getForObject(   // it require resttemplete for http communication
//                            "http://localhost:8082/hotels/"
//                                    + rating.getHotelId(),
//                            Hotel.class
//                    );

                    Hotel hotel = hotelService.getHotel(   // using this beacuse of fring client that automatically communicatte with http request
                            rating.getHotelId()
                    );

                    // Attach hotel to rating
                    rating.setHotel(hotel);

                    return rating;
                })
                .collect(Collectors.toList());

        // 5. Attach ratings to user
        user.setRatings(updatedRatingList);

        return user;
    }


    @Override
    public String Delete(String userId) {
        User user=userRepository.findById(userId).orElseThrow(
                ()->new ResourceNotFoundException("user not found with id"+userId)
        );
        userRepository.delete(user);
        return "User deleted successfully";
    }



    @Override
    public User UpdateUser(String userId,User updatedUser) {
        User user=userRepository.findById(userId).orElseThrow(
                ()-> new ResourceNotFoundException("user not found with this userId")
        );
        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setAbout(updatedUser.getAbout());

        return userRepository.save(user);
    }
}
