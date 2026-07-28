package com.Final_Project_Backend.Final_Project_Backend.repository.mapper;

import com.Final_Project_Backend.Final_Project_Backend.model.OrderItemResponseDTO;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderItemRequestDTOMapper implements RowMapper<OrderItemResponseDTO> {
    @Override
    public OrderItemResponseDTO mapRow(ResultSet rs, int rowNum) throws SQLException {

        return new OrderItemResponseDTO(
                rs.getLong("item_id"),
                rs.getString("item_name"),
                rs.getString("photo_path"),
                rs.getDouble("price"),
                rs.getInt("stock_available"),
                rs.getInt("quantity")

        );
    }
}
