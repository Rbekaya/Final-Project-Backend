package com.Final_Project_Backend.Final_Project_Backend.service;

import com.Final_Project_Backend.Final_Project_Backend.model.AuthenticationResponse;
import com.Final_Project_Backend.Final_Project_Backend.model.User;
import com.Final_Project_Backend.Final_Project_Backend.model.UserResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.OrderRepository;
import com.Final_Project_Backend.Final_Project_Backend.repository.UserRepository;
import com.Final_Project_Backend.Final_Project_Backend.security.CustomUserDetailsService;
import com.Final_Project_Backend.Final_Project_Backend.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	@Override
	public UserResponseDTO saveUser(User user) {
		if (userRepository.findUserByUserName(user.getUserName()) != null) {
			return null;
		}
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.saveUser(user);
	}

	@Override
	public ResponseEntity<?> validateToken(String authHeader) {
		String token = authHeader.replace("Bearer ", "");

		String username = jwtUtil.extractUserName(token);

		UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);

		boolean isValid = jwtUtil.validateToken(token, userDetails);

		if (isValid) {
			User user = userRepository.getUserByUserName(username);
			return ResponseEntity.ok(new UserResponseDTO(user.getFirstName(),user.getLastName(),username,user.getEmail(),user.getPhone(),user.getAddress()));
		}

		return ResponseEntity.status(401).body("Token invalid");
	}

	@Override
	public AuthenticationResponse login(User userRequest) throws Exception {
		String username = userRequest.getUserName();
		String password = userRequest.getPassword();

		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		} catch (Exception e) {
			throw new Exception("invalid username or password");
		}

		UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);
		String token = jwtUtil.generateToken(userDetails);

		return new AuthenticationResponse(token, userDetails.getUsername());
	}

	@Override
	public User getUserByUserName(String userName) {
		User user = userRepository.getUserByUserName(userName);
		if (user == null) {
			throw new RuntimeException("User not found");
		}
		return user;
	}

	@Override
	public User findUserByUserName(String userName) {
		return userRepository.findUserByUserName(userName);
	}

	@Override
	public String deleteUserByUserName(String userName) {
		if (userRepository.getUserByUserName(userName) == null) {
			return "User don't exist";
		}

		orderRepository.deleteAllOrderByUserName(userName);
		return userRepository.deleteUserByUserName(userName);
	}

	@Override
	public User updateUser(User user) {
		return userRepository.updateUser(user);
	}
}
