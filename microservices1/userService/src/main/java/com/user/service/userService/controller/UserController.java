package com.user.service.userService.controller;

import com.user.service.userService.entity.User;
import com.user.service.userService.service.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.flogger.Flogger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j

public class UserController {

    private final  UserService userService;

    @PostMapping()
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User user1 = userService.SaveUser(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(user1);

    }
    int retryCount=1;
    @GetMapping("/{userId}")
    //@CircuitBreaker(name = "ratingHotelBreaker",fallbackMethod = "ratingHotelFallback")
   // @Retry(name = "ratingHotelService",fallbackMethod = "ratingHotelFallback")
   @RateLimiter(name = "userRateLimiter",fallbackMethod = "ratingHotelFallback")
    public ResponseEntity<User> getSingleUser(@PathVariable String userId) {
       log.info("get single user Handler:UserController");
       log.info("Retry count: {}",retryCount);
       retryCount++;
        User user = userService.getUser(userId);
        return ResponseEntity.ok(user);

    }
    // creating fallback method for circuitbreaker


    public  ResponseEntity<User> ratingHotelFallback(String userId,Exception ex){
       log.info("fallback is excuted because service is down: {}",ex.getMessage());
        User user = User.builder()
                .email("dummy@gmail.com")
                .name("Default User")
                .about("Fallback response because dependent service is unavailable")
                .userId(userId)
                .build();
       return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUser() {
       List<User> allUser =userService.getAllUser();
return ResponseEntity.ok(allUser);
    }
    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable String userId){
        userService.Delete(userId);
        return ResponseEntity.ok("user deleted succussfully");
    }
    @PutMapping("/{userId}")
    public ResponseEntity<User> updateUser(
            @PathVariable String userId,
            @RequestBody User user) {

        User updatedUser = userService.UpdateUser(userId, user);
        return ResponseEntity.ok(updatedUser);
    }


}



