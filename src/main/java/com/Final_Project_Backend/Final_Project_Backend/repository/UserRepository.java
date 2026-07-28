package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.model.User;
import com.Final_Project_Backend.Final_Project_Backend.model.UserResponseDTO;

public interface UserRepository {
    UserResponseDTO saveUser (User user);
//    String login (String userName, String password);
    User findUserByUserName(String userName);
    User getUserByUserName (String userName);
    String deleteUserByUserName(String userName);
    User updateUser(User user) ;

}
