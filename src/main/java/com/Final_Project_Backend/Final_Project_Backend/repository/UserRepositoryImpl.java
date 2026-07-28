package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.model.User;
import com.Final_Project_Backend.Final_Project_Backend.model.UserResponseDTO;
import com.Final_Project_Backend.Final_Project_Backend.repository.mapper.UserMapper;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private static final String USER_TABLE_NAME = "users";

	@Override
	public UserResponseDTO saveUser(User user) {

		String sql =
				"INSERT INTO " +
						USER_TABLE_NAME +
						" (first_name, last_name, user_name, password, email, phone, address)" +
						" VALUES(?, ?, ?, ?, ?, ?, ?) ";

		jdbcTemplate.update(
				sql,
				user.getFirstName(),
				user.getLastName(),
				user.getUserName(),
				user.getPassword(),
				user.getEmail(),
				user.getPhone(),
				user.getAddress()
		);

		return new UserResponseDTO(
				user.getFirstName(),
				user.getLastName(),
				user.getUserName(),
				user.getEmail(),
				user.getPhone(),
				user.getAddress()
		);
	}

	@Override
	public User findUserByUserName(String userName) {
		String sql = "SELECT * FROM " + USER_TABLE_NAME + " WHERE user_name =? ";
		List<User> users = jdbcTemplate.query(sql, new UserMapper(), userName);
		return users.isEmpty() ? null : users.get(0);
	}

	@Override
	public User getUserByUserName(String userName) {
		String sql = "SELECT * FROM " + USER_TABLE_NAME + " WHERE user_name = ?";
		try {
			return jdbcTemplate.queryForObject(sql, new UserMapper(), userName);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
	}

	@Override
	public String deleteUserByUserName(String userName) {
		String sql = "DELETE FROM " + USER_TABLE_NAME + " WHERE user_name =?";
		try {
			jdbcTemplate.update(sql, userName);
			return "User Deleted";
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}
	}

	@Override
	public User updateUser(User user) {
		String sql =
			"UPDATE " +
			USER_TABLE_NAME +
			" SET first_name =? , last_name =? , email =? , phone =? , address =?" +
			" WHERE user_id = ?";
		jdbcTemplate.update(
			sql,
			user.getFirstName(),
			user.getLastName(),
			user.getEmail(),
			user.getPhone(),
			user.getAddress(),
			user.getId()
		);

		return getUserByUserName(user.getUserName());
	}
}
