package com.Final_Project_Backend.Final_Project_Backend.service;

import com.Final_Project_Backend.Final_Project_Backend.enums.OrderStatus;
import com.Final_Project_Backend.Final_Project_Backend.model.*;
import com.Final_Project_Backend.Final_Project_Backend.repository.ItemRepository;
import com.Final_Project_Backend.Final_Project_Backend.repository.OrderRepository;
import com.Final_Project_Backend.Final_Project_Backend.repository.UserRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ItemRepository itemRepository;

	@Autowired
	private UserRepository userRepository;

	@Override
	public Long createNewOrder(Order order) {
		User user = userRepository.getUserByUserName(order.getUserName());
		order.setShippingAddress(user.getAddress());
		return orderRepository.createNewOrder(order);
	}

	@Override
	public Order getPendingOrderByUserName(String userName) {
		try{
			return orderRepository.getPendingOrderByUserName(userName);
		}catch (DataAccessException e){
			throw new RuntimeException("Failed to get pending order", e);
		}
	}

	@Override
	public void deleteOrder(Long orderId) {
		orderRepository.deleteOrder(orderId);
	}

	@Override
	public List<Order> getAllOrderByUserName(String userName) {
		try{
			return orderRepository.getAllOrderByUserName(userName);
		} catch (EmptyResultDataAccessException e) {
			return null;
		}catch (DataAccessException e) {
			throw new RuntimeException("Failed to get all orders", e);
		}
	}

	@Override
	public void deleteAllOrderByUserName(String userName) {
		orderRepository.deleteAllOrderByUserName(userName);
	}

	@Override
	public Order closeOrder(String userName) {
		Order order = orderRepository.getPendingOrderByUserName(userName);

		if (order == null) {
			throw new RuntimeException("No pending order");
		}

		for (OrderItemResponseDTO orderItem : order.getItemsList()) {
			Item item = itemRepository.getItemById(orderItem.getItemId());
			if(item.getStockAvailable() < orderItem.getQuantity()){
				throw new RuntimeException("Item " + item.getItemName() + " is out of stock");

			}

			if (orderItem.getQuantity() > orderItem.getStockAvailable()) {
				throw new RuntimeException(
						"Not enough stock for: " + orderItem.getItemName()
				);
			}
		}

		for (OrderItemResponseDTO item : order.getItemsList()) {
			itemRepository.updateItem(item);
		}

		return orderRepository.updateOrderStatus(order.getId(), OrderStatus.CLOSED);
	}

	@Override
	public double updateOrderTotalPrice(Long orderId){
		Order order = orderRepository.getOrderById(orderId);
		if(order == null || order.getItemsList() == null){
			return 0.0;
		}

		double sum =0;
		for (OrderItemResponseDTO item : order.getItemsList()){
			sum += item.getPrice() * item.getQuantity();
		}

		order.setTotalPrice(sum);
		return sum;
	}

	@Override
	public Order getOrderById(Long orderId) {
		return orderRepository.getOrderById(orderId);
	}
}
