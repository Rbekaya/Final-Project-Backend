package com.Final_Project_Backend.Final_Project_Backend.repository;

import com.Final_Project_Backend.Final_Project_Backend.enums.OrderStatus;
import com.Final_Project_Backend.Final_Project_Backend.model.Order;

import java.util.List;

public interface OrderRepository {
    Long createNewOrder(Order order);
    Order getPendingOrderByUserName(String userName);
    Order updateOrderStatus(Long orderId, OrderStatus status);
    Order getOrderById(Long id);
    List<Order> getAllOrderByUserName(String userName);
    void deleteAllOrderByUserName(String userName);
    void deleteOrder(Long orderId);
}
