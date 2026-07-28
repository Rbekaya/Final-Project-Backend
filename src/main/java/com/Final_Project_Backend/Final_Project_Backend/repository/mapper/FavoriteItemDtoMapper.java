package com.Final_Project_Backend.Final_Project_Backend.repository.mapper;

import com.Final_Project_Backend.Final_Project_Backend.model.FavoriteItemDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class FavoriteItemDtoMapper implements RowMapper<FavoriteItemDTO> {
    @Override
    public FavoriteItemDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new FavoriteItemDTO(
                rs.getString("user_name"),
                rs.getLong("item_id"),
                rs.getString("item_name"),
                rs.getString("photo_path"),
                rs.getDouble("price"),
                rs.getInt("stock_available")
        );
    }
}
