package com.Final_Project_Backend.Final_Project_Backend.service;

import com.Final_Project_Backend.Final_Project_Backend.model.Order;
import java.util.List;

public interface OrderService {
    Long createNewOrder(Order order);
    List<Order> getAllOrderByUserName(String userName);
    void deleteAllOrderByUserName(String userName);
    Order closeOrder(String userName);
    Order getPendingOrderByUserName(String userName);
    void deleteOrder(Long orderId);
    double updateOrderTotalPrice(Long orderId);
    Order getOrderById(Long orderId);
}
