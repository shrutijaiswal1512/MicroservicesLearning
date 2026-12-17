package com.user.service.userService.service;

import com.user.service.userService.entity.User;

import java.util.List;

public interface UserService {

    // user operation
    //craete
    User SaveUser(User user);

    // get all user
    List<User> getAllUser();

    //get single user
    User getUser(String userId);

    // delete
    String Delete(String userId);

    // update
   User UpdateUser(String userId ,User user);

}
