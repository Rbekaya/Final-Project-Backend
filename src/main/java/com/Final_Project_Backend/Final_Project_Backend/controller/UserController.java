package com.Final_Project_Backend.Final_Project_Backend.controller;

import com.Final_Project_Backend.Final_Project_Backend.model.AuthenticationResponse;
import com.Final_Project_Backend.Final_Project_Backend.model.User;
import com.Final_Project_Backend.Final_Project_Backend.model.UserResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("public/register")
	public ResponseEntity<?> saveUser(@RequestBody User user) {
		UserResponseDTO userResponseDTO = userService.saveUser(user);
		if (userResponseDTO == null) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Username or email already exists");
		}

		return ResponseEntity.status(HttpStatus.CREATED).body(userResponseDTO);
	}

	@GetMapping("/validate")
	public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String authHeader) {
		return userService.validateToken(authHeader);
	}

	@PostMapping("public/login")
	public AuthenticationResponse login(@RequestBody User user) throws Exception {
		return userService.login(user);
	}

	@GetMapping("/userName/{userName}")
	public User getUserByUserName(@PathVariable String userName) {
		return userService.findUserByUserName(userName);
	}

	@DeleteMapping("/delete/{userName}")
	public String deleteUserByUserName(@PathVariable String userName) {
		return userService.deleteUserByUserName(userName);
	}

	@PutMapping("/update")
	public User updateUser(@RequestBody User user) {
		return userService.updateUser(user);
	}
}
