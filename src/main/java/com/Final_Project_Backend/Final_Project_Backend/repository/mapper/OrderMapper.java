package com.Final_Project_Backend.Final_Project_Backend.repository.mapper;

import com.Final_Project_Backend.Final_Project_Backend.enums.OrderStatus;
import com.Final_Project_Backend.Final_Project_Backend.model.Order;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderMapper implements RowMapper<Order> {

    @Override
    public Order mapRow(ResultSet rs, int rowNum) throws SQLException {

        Order order = new Order();

        order.setId(rs.getLong("order_id"));
        order.setUserName(rs.getString("user_name"));
        order.setDate(rs.getDate("order_date").toLocalDate());
        order.setShippingAddress(rs.getString("shipping_address"));
        order.setTotalPrice(rs.getDouble("total_price"));

        String status = rs.getString("order_status");

        if (status != null) {
            order.setOrderStatus(OrderStatus.valueOf(status.toUpperCase()));
        }
        order.setItemsList(new ArrayList<>());

        return order;
    }
}