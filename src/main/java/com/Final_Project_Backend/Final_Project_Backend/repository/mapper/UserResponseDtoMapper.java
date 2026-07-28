package com.Final_Project_Backend.Final_Project_Backend.repository.mapper;

import com.Final_Project_Backend.Final_Project_Backend.model.UserResponseDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UserResponseDtoMapper implements RowMapper<UserResponseDTO> {


    @Override
    public UserResponseDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new UserResponseDTO(
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("user_name"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("address")

                );
    }
}
