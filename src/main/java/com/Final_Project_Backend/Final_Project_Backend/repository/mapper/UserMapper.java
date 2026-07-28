package com.Final_Project_Backend.Final_Project_Backend.repository.mapper;

import com.Final_Project_Backend.Final_Project_Backend.model.User;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;

public class UserMapper implements RowMapper<User> {

	@Override
	public User mapRow(ResultSet rs, int rowNum) throws SQLException {
		return new User(
			rs.getLong("user_id"),
			rs.getString("first_name"),
			rs.getString("last_name"),
			rs.getString("user_name"),
			rs.getString("password"),
			rs.getString("email"),
			rs.getString("phone"),
			rs.getString("address")
		);
	}
}
