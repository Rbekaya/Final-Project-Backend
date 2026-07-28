package com.Final_Project_Backend.Final_Project_Backend.service;

import com.Final_Project_Backend.Final_Project_Backend.model.AuthenticationResponse;
import com.Final_Project_Backend.Final_Project_Backend.model.User;
import com.Final_Project_Backend.Final_Project_Backend.model.UserResponseDTO;
import org.springframework.http.ResponseEntity;

public interface UserService {
	UserResponseDTO saveUser(User user);
	ResponseEntity<?> validateToken(String authHeader);
	AuthenticationResponse login(User user) throws Exception;
	User getUserByUserName(String userName);
	User findUserByUserName(String userName);
	String deleteUserByUserName(String userName);
	User updateUser(User user);
}
