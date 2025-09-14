package com.micro.user.service;



import com.micro.user.entity.UserEntity;

import java.util.List;

public interface UserService {
// save user
    UserEntity save(UserEntity userentity);
    UserEntity getUserByUsername(String userId);
    List<UserEntity> getAllUsers();

    // update and delete user  can be also


}
